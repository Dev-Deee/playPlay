const input = require("prompt-sync")();

function daysOfChristmas() {
    let userInput;

    do {
        userInput = Number(input("Enter a day (1–12): "));
    } while (userInput < 1 || userInput > 12 || isNaN(userInput));

    return userInput;
}

function twelveDaysOfChristmasSongs(day) {
    switch (day) {
        case 12:
            console.log("Twelve drummers drumming");
        case 11:
            console.log("Eleven pipers piping");
        case 10:
            console.log("Ten lords a-leaping");
        case 9:
            console.log("Nine ladies dancing");
        case 8:
            console.log("Eight maids a-milking");
        case 7:
            console.log("Seven swans a-swimming");
        case 6:
            console.log("Six geese a-laying");
        case 5:
            console.log("Five gold rings");
        case 4:
            console.log("Four calling birds");
        case 3:
            console.log("Three French hens");
        case 2:
            console.log("Two turtle doves");
        case 1:
            console.log("A partridge in a pear tree");
            break;
    }
}

const day = daysOfChristmas();
twelveDaysOfChristmasSongs(day);

