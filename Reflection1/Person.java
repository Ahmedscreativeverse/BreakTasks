package Reflection1;

public class Person {
    
        String name;
        Problem[] problems;
        int count;

        Person(String name) {
            this.name = name;
            this.problems = new Problem[10];
            this.count = 0;
        }

        void addProblem(Problem pro) {
            problems[count] = pro;
            count++;
        }

        void solveProblem(int index) {
            problems[index].isSolved = true;
        }

            }

