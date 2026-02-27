package com.example.examsimulator.repository

import com.example.examsimulator.model.Question

class QuestionRepository {

    fun getQuestions(): List<Question> {
        return listOf(
            Question(
                1,
                "Które z poniższych nie jest językiem programowania?",
                listOf("Python", "Java", "HTML", "Kotlin"),
                2,
                "Programowanie"
            ),
            Question(
                2,
                "Co oznacza skrót SDK?",
                listOf(
                    "Software Development Kit",
                    "System Design Kit",
                    "Standard Developer Kit",
                    "Software Deployment Kit"
                ),
                0,
                "Narzędzia"
            ),
            Question(
                3,
                "Która z tych struktur danych działa w trybie LIFO?",
                listOf("Kolejka", "Stos", "Lista", "Mapa"),
                1,
                "Struktury danych"
            ),
            Question(
                4,
                "Jakie jest domyślne słowo kluczowe dla zmiennych w Kotlinie?",
                listOf("var", "let", "val/var", "const"),
                2,
                "Kotlin"
            ),
            Question(
                5,
                "Który system kontroli wersji jest najpopularniejszy?",
                listOf("SVN", "Mercurial", "Git", "CVS"),
                2,
                "Narzędzia"
            ),
            Question(
                6,
                "Co oznacza skrót API?",
                listOf(
                    "Application Programming Interface",
                    "Advanced Program Integration",
                    "Application Process Interface",
                    "Automated Program Installation"
                ),
                0,
                "Programowanie"
            ),
            Question(
                7,
                "Która z tych nie jest relacyjną bazą danych?",
                listOf("MySQL", "PostgreSQL", "MongoDB", "SQLite"),
                2,
                "Bazy danych"
            ),
            Question(
                8,
                "Jaki jest wynik operacji 5/2 w Kotlinie dla Int?",
                listOf("2.5", "2", "2.0", "Błąd kompilacji"),
                1,
                "Kotlin"
            ),
            Question(
                9,
                "Który wzorzec projektowy jest używany w Androidzie do obserwacji danych?",
                listOf("Singleton", "Factory", "Observer", "Builder"),
                2,
                "Android"
            ),
            Question(
                10,
                "Co to jest ViewModel w Androidzie?",
                listOf(
                    "Klasa do przechowywania danych UI",
                    "Layout XML",
                    "Rodzaj aktywności",
                    "Fragment"
                ),
                0,
                "Android"
            )
        )
    }
}