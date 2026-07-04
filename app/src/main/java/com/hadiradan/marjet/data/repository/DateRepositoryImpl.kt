package com.hadiradan.marjet.data.repository

import com.hadiradan.marjet.domain.model.datepicker.GregorianDate
import com.hadiradan.marjet.domain.model.datepicker.PersianDate
import com.hadiradan.marjet.domain.repository.DateRepository
import java.util.Calendar
import javax.inject.Inject


class DateRepositoryImpl @Inject constructor() : DateRepository {

    override fun getCurrentDate(): PersianDate {
        val calendar = Calendar.getInstance()
        val gregorianYear = calendar.get(Calendar.YEAR)
        val gregorianMonth = calendar.get(Calendar.MONTH) + 1
        val gregorianDay = calendar.get(Calendar.DAY_OF_MONTH)

        return gregorianToPersian(gregorianYear, gregorianMonth, gregorianDay)
    }

    override fun isValidDate(year: Int, month: Int, day: Int): Boolean {
        if (year < 1300 || year > 1500) return false
        if (month < 1 || month > 12) return false
        if (day < 1) return false

        val maxDays = getDaysInMonth(year, month)
        return day <= maxDays
    }

    override fun getDaysInMonth(year: Int, month: Int): Int {
        return when (month) {
            in 1..6 -> 31
            in 7..11 -> 30
            12 -> if (isLeapYear(year)) 30 else 29
            else -> 0
        }
    }

    private fun isLeapYear(year: Int): Boolean {
        val breaks = intArrayOf(-61, 9, 38, 199, 426, 686, 756, 818, 1111, 1181, 1210, 1635, 2060, 2097, 2192, 2262, 2324, 2394, 2456, 3178)
        val gy = year + 621
        var leapJ = -14
        var jp = breaks[0]

        var jump = 0
        for (j in 1 until breaks.size) {
            val jm = breaks[j]
            jump = jm - jp
            if (year < jm) break
            leapJ += (jump / 33 * 8 + (jump % 33) / 4)
            jp = jm
        }
        var n = year - jp

        if (jump - n < 6) n = n - jump + (jump + 4) / 33 * 33

        var leap = ((n + 1) % 33 - 1) % 4
        if (leap == -1) leap = 4

        return leap == 0
    }

    fun jalaliToGregorian(
        jy: Int,
        jm: Int,
        jd: Int
    ): GregorianDate {

        var jyVar = jy
        var jmVar = jm
        var jdVar = jd

        jyVar += 1595

        var days =
            -355668 +
                    (365 * jyVar) +
                    (jyVar / 33 * 8) +
                    ((jyVar % 33 + 3) / 4) +
                    jdVar

        days += if (jmVar < 7) {
            (jmVar - 1) * 31
        } else {
            ((jmVar - 7) * 30) + 186
        }

        var gy = 400 * (days / 146097)

        days %= 146097

        if (days > 36524) {

            gy += 100 * (--days / 36524)

            days %= 36524

            if (days >= 365) {
                days++
            }
        }

        gy += 4 * (days / 1461)

        days %= 1461

        if (days > 365) {

            gy += (days - 1) / 365

            days = (days - 1) % 365
        }

        var gd = days + 1

        val salA = intArrayOf(
            0,
            31,
            if ((gy % 4 == 0 && gy % 100 != 0) || gy % 400 == 0)
                29
            else
                28,
            31,
            30,
            31,
            30,
            31,
            31,
            30,
            31,
            30,
            31
        )

        var gm = 0

        while (gm < 13 && gd > salA[gm]) {

            gd -= salA[gm]
            gm++
        }

        return GregorianDate(
            gy,
            gm,
            gd
        )
    }

    override fun getFirstDayOfMonth(
        year: Int,
        month: Int
    ): Int {

        val gregorian = jalaliToGregorian(year, month, 1)

        val calendar = Calendar.getInstance().apply {
            set(
                gregorian.year,
                gregorian.month - 1,
                gregorian.day
            )
        }

        val dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK)

        return when (dayOfWeek) {

            Calendar.SATURDAY -> 0
            Calendar.SUNDAY -> 1
            Calendar.MONDAY -> 2
            Calendar.TUESDAY -> 3
            Calendar.WEDNESDAY -> 4
            Calendar.THURSDAY -> 5
            Calendar.FRIDAY -> 6

            else -> 0
        }
    }



    private fun gregorianToPersian(gy: Int, gm: Int, gd: Int): PersianDate {

        val gdm = intArrayOf(0,31,59,90,120,151,181,212,243,273,304,334)

        var jy: Int
        val gy2: Int
        if (gy > 1600) {
            jy = 979
            gy2 = gy - 1600
        } else {
            jy = 0
            gy2 = gy - 621
        }

        val gy3 = if (gm > 2) gy2 + 1 else gy2

        var days =
            365 * gy2 +
                    (gy3 + 3) / 4 -
                    (gy3 + 99) / 100 +
                    (gy3 + 399) / 400 -
                    80 +
                    gd +
                    gdm[gm - 1]

        jy += 33 * (days / 12053)
        days %= 12053

        jy += 4 * (days / 1461)
        days %= 1461

        if (days > 365) {
            jy += (days - 1) / 365
            days = (days - 1) % 365
        }

        val jm = if (days < 186)
            1 + days / 31
        else
            7 + (days - 186) / 30

        val jd =
            if (days < 186)
                1 + days % 31
            else
                1 + (days - 186) % 30

        return PersianDate(jy, jm, jd)
    }

}