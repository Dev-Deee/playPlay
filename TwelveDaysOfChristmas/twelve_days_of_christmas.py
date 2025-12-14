def days_of_christmas():
    while True:
        user_input = input("Enter a day (1–12): ")

        if not user_input.isdigit():
            continue

        day = int(user_input)

        if 1 <= day <= 12:
            return day


def twelve_days_of_christmas_songs(day):
    songs = [
        "A partridge in a pear tree",
        "Two turtle doves",
        "Three French hens",
        "Four calling birds",
        "Five gold rings",
        "Six geese a-laying",
        "Seven swans a-swimming",
        "Eight maids a-milking",
        "Nine ladies dancing",
        "Ten lords a-leaping",
        "Eleven pipers piping",
        "Twelve drummers drumming"
    ]

    for verses in range(day - 1, -1, -1):
        print(songs[verses])


day = days_of_christmas()
twelve_days_of_christmas_songs(day)

