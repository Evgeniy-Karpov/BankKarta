public class Praktikum {
    public static void main(String[] args) {
        String nameToCheck = "Тимоти Шаламе"; // Тестируемое имя
        Account account = new Account(nameToCheck);
        boolean isValid = account.checkNameToEmboss();

        System.out.println("Результат проверки для имени '" + nameToCheck + "': " + isValid);
        /*
             В этом методе заложи логику работы с классом Account.
             Нужно создать экземпляр класса Account: в качестве аргумента передать тестируемое имя
             и вызвать метод, который проверяет, можно ли использовать фамилию и имя для печати на банковской карте.
         */
    }

}
