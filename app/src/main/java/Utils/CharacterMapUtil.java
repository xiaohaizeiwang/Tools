package Utils;


public class CharacterMapUtil {
    public static String Plaintext2Ciphertext(String plaintext) {

        String ciphertext="";
        for(int i=0;i<plaintext.length();i++)
        {
            char c=plaintext.charAt(i);
            switch(c)
            {
                case '0':
                    ciphertext= ciphertext + '9';
                    break;
                case '1':
                    ciphertext= ciphertext + '6';
                    break;
                case '2':
                    ciphertext= ciphertext + '8';
                    break;
                case '3':
                    ciphertext= ciphertext + '3';
                    break;
                case '4':
                    ciphertext= ciphertext + '0';
                    break;
                case '5':
                    ciphertext= ciphertext + '2';
                    break;
                case '6':
                    ciphertext= ciphertext + '7';
                    break;
                case '7':
                    ciphertext= ciphertext + '1';
                    break;
                case '8':
                    ciphertext= ciphertext + '4';
                    break;
                case '9':
                    ciphertext= ciphertext + '5';
                    break;
                case 'a':
                    ciphertext= ciphertext + 'k';
                    break;
                case 'b':
                    ciphertext= ciphertext + 'l';
                    break;
                case 'c':
                    ciphertext= ciphertext + 'm';
                    break;
                case 'd':
                    ciphertext= ciphertext + 'z';
                    break;
                case 'e':
                    ciphertext= ciphertext + 'n';
                    break;
                case 'f':
                    ciphertext= ciphertext + 'y';
                    break;
                case 'g':
                    ciphertext= ciphertext + 'x';
                    break;
                case 'h':
                    ciphertext= ciphertext + 'w';
                    break;
                case 'i':
                    ciphertext= ciphertext + 'q';
                    break;
                case 'j':
                    ciphertext= ciphertext + 'j';
                    break;
                case 'k':
                    ciphertext= ciphertext + 'i';
                    break;
                case 'l':
                    ciphertext= ciphertext + 'h';
                    break;
                case 'm':
                    ciphertext= ciphertext + 'g';
                    break;
                case 'n':
                    ciphertext= ciphertext + 'o';
                    break;
                case 'o':
                    ciphertext= ciphertext + 's';
                    break;
                case 'p':
                    ciphertext= ciphertext + 'p';
                    break;
                case 'q':
                    ciphertext= ciphertext + 'v';
                    break;
                case 'r':
                    ciphertext= ciphertext + 'r';
                    break;
                case 's':
                    ciphertext= ciphertext + 'c';
                    break;
                case 't':
                    ciphertext= ciphertext + 't';
                    break;
                case 'u':
                    ciphertext= ciphertext + 'f';
                    break;
                case 'v':
                    ciphertext= ciphertext + 'b';
                    break;
                case 'w':
                    ciphertext= ciphertext + 'u';
                    break;
                case 'x':
                    ciphertext= ciphertext + 'e';
                    break;
                case 'y':
                    ciphertext= ciphertext + 'a';
                    break;
                case 'z':
                    ciphertext= ciphertext + 'd';
                    break;
                case 'A':
                    ciphertext= ciphertext + 'K';
                    break;
                case 'B':
                    ciphertext= ciphertext + 'L';
                    break;
                case 'C':
                    ciphertext= ciphertext + 'M';
                    break;
                case 'D':
                    ciphertext= ciphertext + 'Z';
                    break;
                case 'E':
                    ciphertext= ciphertext + 'N';
                    break;
                case 'F':
                    ciphertext= ciphertext + 'Y';
                    break;
                case 'G':
                    ciphertext= ciphertext + 'X';
                    break;
                case 'H':
                    ciphertext= ciphertext + 'W';
                    break;
                case 'I':
                    ciphertext= ciphertext + 'Q';
                    break;
                case 'J':
                    ciphertext= ciphertext + 'J';
                    break;
                case 'K':
                    ciphertext= ciphertext + 'I';
                    break;
                case 'L':
                    ciphertext= ciphertext + 'H';
                    break;
                case 'M':
                    ciphertext= ciphertext + 'G';
                    break;
                case 'N':
                    ciphertext= ciphertext + 'O';
                    break;
                case 'O':
                    ciphertext= ciphertext + 'S';
                    break;
                case 'P':
                    ciphertext= ciphertext + 'P';
                    break;
                case 'Q':
                    ciphertext= ciphertext + 'V';
                    break;
                case 'R':
                    ciphertext= ciphertext + 'R';
                    break;
                case 'S':
                    ciphertext= ciphertext + 'C';
                    break;
                case 'T':
                    ciphertext= ciphertext + 'T';
                    break;
                case 'U':
                    ciphertext= ciphertext + 'F';
                    break;
                case 'V':
                    ciphertext= ciphertext + 'B';
                    break;
                case 'W':
                    ciphertext= ciphertext + 'U';
                    break;
                case 'X':
                    ciphertext= ciphertext + 'E';
                    break;
                case 'Y':
                    ciphertext= ciphertext + 'A';
                    break;
                case 'Z':
                    ciphertext= ciphertext + 'D';
                    break;
                default:
                    ciphertext= ciphertext + c;
                    break;
            }
        }
        return ciphertext;
    }

    public static String Ciphertext2Plaintext(String ciphertext) {

        String plaintext="";
        for(int i=0;i<ciphertext.length();i++)
        {
            char c=ciphertext.charAt(i);
            switch(c)
            {
                case '9':
                    plaintext= plaintext + '0';
                    break;
                case '6':
                    plaintext= plaintext + '1';
                    break;
                case '8':
                    plaintext= plaintext + '2';
                    break;
                case '3':
                    plaintext= plaintext + '3';
                    break;
                case '0':
                    plaintext= plaintext + '4';
                    break;
                case '2':
                    plaintext= plaintext + '5';
                    break;
                case '7':
                    plaintext= plaintext + '6';
                    break;
                case '1':
                    plaintext= plaintext + '7';
                    break;
                case '4':
                    plaintext= plaintext + '8';
                    break;
                case '5':
                    plaintext= plaintext + '9';
                    break;
                case 'k':
                    plaintext= plaintext + 'a';
                    break;
                case 'l':
                    plaintext= plaintext + 'b';
                    break;
                case 'm':
                    plaintext= plaintext + 'c';
                    break;
                case 'z':
                    plaintext= plaintext + 'd';
                    break;
                case 'n':
                    plaintext= plaintext + 'e';
                    break;
                case 'y':
                    plaintext= plaintext + 'f';
                    break;
                case 'x':
                    plaintext= plaintext + 'g';
                    break;
                case 'w':
                    plaintext= plaintext + 'h';
                    break;
                case 'q':
                    plaintext= plaintext + 'i';
                    break;
                case 'j':
                    plaintext= plaintext + 'j';
                    break;
                case 'i':
                    plaintext= plaintext + 'k';
                    break;
                case 'h':
                    plaintext= plaintext + 'l';
                    break;
                case 'g':
                    plaintext= plaintext + 'm';
                    break;
                case 'o':
                    plaintext= plaintext + 'n';
                    break;
                case 's':
                    plaintext= plaintext + 'o';
                    break;
                case 'p':
                    plaintext= plaintext + 'p';
                    break;
                case 'v':
                    plaintext= plaintext + 'q';
                    break;
                case 'r':
                    plaintext= plaintext + 'r';
                    break;
                case 'c':
                    plaintext= plaintext + 's';
                    break;
                case 't':
                    plaintext= plaintext + 't';
                    break;
                case 'f':
                    plaintext= plaintext + 'u';
                    break;
                case 'b':
                    plaintext= plaintext + 'v';
                    break;
                case 'u':
                    plaintext= plaintext + 'w';
                    break;
                case 'e':
                    plaintext= plaintext + 'x';
                    break;
                case 'a':
                    plaintext= plaintext + 'y';
                    break;
                case 'd':
                    plaintext= plaintext + 'z';
                    break;
                case 'K':
                    plaintext= plaintext + 'A';
                    break;
                case 'L':
                    plaintext= plaintext + 'B';
                    break;
                case 'M':
                    plaintext= plaintext + 'C';
                    break;
                case 'Z':
                    plaintext= plaintext + 'D';
                    break;
                case 'N':
                    plaintext= plaintext + 'E';
                    break;
                case 'Y':
                    plaintext= plaintext + 'F';
                    break;
                case 'X':
                    plaintext= plaintext + 'G';
                    break;
                case 'W':
                    plaintext= plaintext + 'H';
                    break;
                case 'Q':
                    plaintext= plaintext + 'I';
                    break;
                case 'J':
                    plaintext= plaintext + 'J';
                    break;
                case 'I':
                    plaintext= plaintext + 'K';
                    break;
                case 'H':
                    plaintext= plaintext + 'L';
                    break;
                case 'G':
                    plaintext= plaintext + 'M';
                    break;
                case 'O':
                    plaintext= plaintext + 'N';
                    break;
                case 'S':
                    plaintext= plaintext + 'O';
                    break;
                case 'P':
                    plaintext= plaintext + 'P';
                    break;
                case 'V':
                    plaintext= plaintext + 'Q';
                    break;
                case 'R':
                    plaintext= plaintext + 'R';
                    break;
                case 'C':
                    plaintext= plaintext + 'S';
                    break;
                case 'T':
                    plaintext= plaintext + 'T';
                    break;
                case 'F':
                    plaintext= plaintext + 'U';
                    break;
                case 'B':
                    plaintext= plaintext + 'V';
                    break;
                case 'U':
                    plaintext= plaintext + 'W';
                    break;
                case 'E':
                    plaintext= plaintext + 'X';
                    break;
                case 'A':
                    plaintext= plaintext + 'Y';
                    break;
                case 'D':
                    plaintext= plaintext + 'Z';
                    break;
                default:
                    plaintext= plaintext + c;
                    break;
            }
        }
        return plaintext;
    }
}
