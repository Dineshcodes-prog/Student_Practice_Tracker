===================Pseudocode======================

START

CREATE class Student

    DECLARE name
    DECLARE courseName
    DECLARE completedTopics
    DECLARE questionsSolved

    METHOD setDetails(name, courseName)
        SET student name
        SET course name
    END METHOD

    METHOD setProgress(completedTopics, questionsSolved)
        SET completed topics
        SET questions solved
    END METHOD

    METHOD displayDetails()
        DISPLAY student name
        DISPLAY course name
    END METHOD

    METHOD displayProgress()
        DISPLAY completed topics
        DISPLAY questions solved
    END METHOD

    METHOD addTopics(newCompletedTopics)
        ADD new completed topics to completed topics
        RETURN updated completed topics
    END METHOD

    METHOD addQuestions(newCompletedQuestion)
        ADD new completed questions to questions solved
        RETURN updated questions solved
    END METHOD

END class Student


CREATE main method

    DISPLAY "STUDENT PRACTICE TRACKER"

    CREATE Scanner object
    CREATE Student object

    INPUT student name
    INPUT course name
    INPUT completed topics
    INPUT questions solved

    CALL setDetails() with student name and course name
    CALL setProgress() with completed topics and questions solved

    REPEAT

        DISPLAY MENU
        DISPLAY "1. View Student Details"
        DISPLAY "2. View Progress"
        DISPLAY "3. Add Completed Topics"
        DISPLAY "4. Add Solved Questions"
        DISPLAY "5. Exit"

        INPUT choice

        SWITCH choice

            CASE 1:
                CALL displayDetails()
                BREAK

            CASE 2:
                CALL displayProgress()
                BREAK

            CASE 3:
                INPUT new completed topics
                CALL addTopics()
                DISPLAY updated completed topics
                BREAK

            CASE 4:
                INPUT new completed questions
                CALL addQuestions()
                DISPLAY updated questions solved
                BREAK

            CASE 5:
                DISPLAY "Thank You for using Student Practice Tracker"
                DISPLAY "Keep Practicing!"
                BREAK

            DEFAULT:
                DISPLAY "Invalid Choice"
                DISPLAY "Please Select Choice Between 1 to 5"

        END SWITCH

    UNTIL choice = 5

    CLOSE Scanner

END
