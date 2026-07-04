package com.hadiradan.marjet.data.remote.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.hadiradan.marjet.data.remote.api.PersonApi
import com.hadiradan.marjet.domain.model.person.Person

class PersonSearchPagingSource(
    private val api: PersonApi,
    private val query: String
) : PagingSource<Int, Person>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Person> {
        return try {
            val page = params.key ?: 1
            val response = api.searchPerson(
                query = query,
                page = page,
                pageSize = params.loadSize
            )

            val persons = response.items.map { dto ->
                Person(
                    personId = dto.personId.toString(),
                    fullName = dto.fullName,
                    mobile = dto.mobile,
                    personGroups = dto.personGroupsStr
                )
            }

            LoadResult.Page(
                data = persons,
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (persons.isEmpty()) null else page + 1
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Person>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }
}