package com.albamon.app.data.model

data class Job(
    val id: String,
    val title: String,
    val company: String,
    val location: String,
    val salary: String,
    val workType: String,
    val imageUrl: String? = null,
    val url: String,
    val isUrgent: Boolean = false,
    val tags: List<String> = emptyList(),
    val postedDate: String
)

data class Filter(
    val id: String,
    val name: String,
    val type: FilterType,
    val isSelected: Boolean = false
)

enum class FilterType {
    LOCATION,
    JOB_TYPE,
    SALARY,
    WORK_TYPE
}

// 샘플 데이터
object SampleData {
    val sampleJobs = listOf(
        Job(
            id = "1",
            title = "카페 알바생 모집",
            company = "스타벅스 강남점",
            location = "서울 강남구",
            salary = "시급 10,000원",
            workType = "파트타임",
            url = "https://m.albamon.com/job/1",
            isUrgent = true,
            tags = listOf("급구", "교통비지급"),
            postedDate = "2025-08-16"
        ),
        Job(
            id = "2",
            title = "편의점 야간 알바",
            company = "CU 역삼점",
            location = "서울 강남구",
            salary = "시급 12,000원",
            workType = "파트타임",
            url = "https://m.albamon.com/job/2",
            tags = listOf("야간수당", "주휴수당"),
            postedDate = "2025-08-15"
        ),
        Job(
            id = "3",
            title = "배달 라이더 모집",
            company = "배달의민족",
            location = "서울 전체",
            salary = "건당 3,000원~",
            workType = "프리랜서",
            url = "https://m.albamon.com/job/3",
            tags = listOf("자유출퇴근", "인센티브"),
            postedDate = "2025-08-14"
        )
    )
    
    val sampleFilters = listOf(
        Filter("seoul", "서울", FilterType.LOCATION),
        Filter("gyeonggi", "경기", FilterType.LOCATION),
        Filter("incheon", "인천", FilterType.LOCATION),
        Filter("cafe", "카페", FilterType.JOB_TYPE),
        Filter("convenience", "편의점", FilterType.JOB_TYPE),
        Filter("delivery", "배달", FilterType.JOB_TYPE),
        Filter("parttime", "파트타임", FilterType.WORK_TYPE),
        Filter("fulltime", "정규직", FilterType.WORK_TYPE)
    )
}
