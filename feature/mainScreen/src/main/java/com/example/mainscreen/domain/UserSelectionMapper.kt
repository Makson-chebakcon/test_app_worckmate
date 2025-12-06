package com.example.mainscreen.domain

class UserSelectionMapper {

    fun mapGender(name: String): String {
        return when (name) {
            "Мужской" -> "male"
            "Женский" -> "female"
            else -> ""
        }
    }

    fun mapCountry(name: String): String {
        return when (name) {
            "Австралия" -> "au"
            "Бразилия" -> "br"
            "Канада" -> "ca"
            "Швейцария" -> "ch"
            "Германия" -> "de"
            "Дания" -> "dk"
            "Испания" -> "es"
            "Финляндия" -> "fi"
            "Франция" -> "fr"
            "Великобритания" -> "gb"
            "Ирландия" -> "ie"
            "Индия" -> "in"
            "Иран" -> "ir"
            "Мексика" -> "mx"
            "Нидерланды" -> "nl"
            "Норвегия" -> "no"
            "Новая Зеландия" -> "nz"
            "Сербия" -> "rs"
            "Турция" -> "tr"
            "Украина" -> "ua"
            "США" -> "us"
            else -> ""
        }
    }
}

