package com.hadiradan.marjet.data.remote.mapper.person

import com.hadiradan.marjet.data.remote.dto.preson.PersonDto
import com.hadiradan.marjet.domain.model.person.Person

fun PersonDto.toDomain() = Person(
    personId = personId.toString(),
    fullName = fullName,
    mobile = mobile,
    personGroups = personGroupsStr
)
