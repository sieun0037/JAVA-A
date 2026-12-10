//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() throws IOException {
    String[][] classA = new String[][]{{"1111", "홍길동"}, {"1222", "박길동"},
            {"1333", "정길동"}, {"1444", "김길동"}, {"1555", "이길동"}};
    String[][] classB = new String[][]{{"2111", "함길동"}, {"2222", "한길동"},
            {"2333", "고길동"}, {"2444", "꼿길동"}, {"2555", "장길동"}, {"2666", "허길동"}};
    String[][][] grade = new String[][][]{classA, classB};

    int size = 0;
    for (int i = 0; i < grade.length - 1; i++) {
        size = grade[i].length;
        if (grade[i].length < grade[i + 1].length)
            size = grade[i + 1].length;

    }
    int[][][] score = new int[grade.length][size][Macro.Subject.values().length];
    int[][][] result = new int[grade.length][size][Macro.Item.values().length];
    float[][] avg = new float[grade.length][size];
    float[] classAvg = new float[grade.length];

    Input input = new Input();
    for (int i = 0; i < grade.length; i++)
        input.readData(i + 1, grade[i], score[i]);

    Process process = new Process();
    process.total(score, result);
    process.classRanking(grade, score, result);
    process.gradeRanking(score, result);
    //  process.resort(grade, score, result);




    Output output = new Output();
    output.display(grade, score, result);
}