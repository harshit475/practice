package Assignment1_TicTacToe;

import java.util.List;
import java.util.Scanner;


/*

Tic Tac Toe Assignment1_TicTacToe.Game :
Functional Requirement -
1. 2 Users are playing alternatively with X, O
2. If winner/draw exist stop the game.
3. Implement undo functionality (****** Pending ******)
 */
public class TicTacToe {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Assignment1_TicTacToe.Player 1 name with symbol X : " );
        String p1Name = sc.nextLine().trim();
        System.out.println("Enter the Assignment1_TicTacToe.Player 2 name with symbol O : " );
        String p2Name = sc.nextLine().trim();
        Player p1 = new Player(p1Name, 'X');
        Player p2 = new Player(p2Name, 'O');
        List<Player> players = List.of(p1,p2);

        System.out.println("(Assignment1_TicTacToe.Board Dimension will be nXn) Enter n : " );
        int n = sc.nextInt();
        Board board = new Board(n);
        Game game = new Game(players, board);

        game.play();

    }

}

class Player{
    private final String name;
    private final char symbol;

    public Player(String name, char symbol){
        this.name = name;
        this.symbol = symbol;
    }

    public String getName(){
        return name;
    }

    public char getSymbol(){
        return symbol;
    }

}

class Board {
    private int dimension;

    public char[][] getBoard() {
        return board;
    }

    public int getDimension() {
        return dimension;
    }

    private final char[][] board;

    public Board(int dimension) {
        this.dimension = dimension;
        this.board = new char[dimension][dimension];
        int cnt = 0;
        for(int i=0;i<dimension;i++){
            for(int j=0;j<dimension;j++){
                this.board[i][j] = (char) ('0'+cnt);
                cnt++;
            }
            System.out.println();
        }
    }

    void print(){
        for(int i=0;i<dimension;i++){
            for(int j=0;j<dimension;j++){
                System.out.print(this.board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public boolean hasWinner(Player player){
        char symbol = player.getSymbol();

        for(int i=0;i<dimension;i++){
            boolean temp = true;
            for(int j=0;j<dimension;j++){
                if(board[i][j]!=symbol){
                    temp = false;
                    break;
                }
            }
            if(temp) return true;
        }
        for(int i=0;i<dimension;i++){
            boolean temp = true;
            for(int j=0;j<dimension;j++){
                if(board[j][i]!=symbol){
                    temp = false;
                    break;
                }
            }
            if(temp) return true;
        }

        boolean temp = true;
        for(int i=0;i<dimension;i++){
            if(board[i][i]!=symbol){
                temp = false;
                break;
            }
        }
        if(temp) return true;

        temp = true;
        for(int i=0;i<dimension;i++){
            if(board[i][dimension-1-i]!=symbol){
                temp = false;
                break;
            }
        }
        if(temp) return true;

        return false;

    }

    public boolean isFull() {
        for(int i=0;i<dimension;i++){
            for(int j=0;j<dimension;j++){
                if(board[i][j]!='X' && board[i][j]!='O'){
                    return false;

                }
            }
        }
        return true;
    }

    boolean fillValue(Player p, int input){

        if(input<0 || input>=dimension*dimension) return false;

        int x = input/dimension;
        int y = input%dimension;

        if(board[x][y]=='O' || board[x][y]=='X') return false;
        board[x][y]=p.getSymbol();
        return true;
    }
}
class Game{
    private  final List<Player> playerList;
    private int turn;
    private final Board board;

    public Game(List<Player> playerList, Board board){
        this.playerList = playerList;
        this.turn = 0;
        this.board = board;
    }

    void play() {

        System.out.println("********  GAME STARTED **********");
        while(true){
            int n = this.board.getDimension();
            Player curPlayer = playerList.get(turn);

            System.out.println("Current Assignment1_TicTacToe.Board");
            this.board.print();

            System.out.println("Input place for - " + curPlayer.getName());

            Scanner sc = new Scanner(System.in);
            int input = sc.nextInt();
            if(!this.board.fillValue(curPlayer,input)){
                System.out.println("Invalid position entered");
                continue;
            }


            if(this.board.hasWinner(curPlayer)){
                System.out.println("We got the winner --" + curPlayer.getName());
                break;
            }

            if(this.board.isFull()){
                System.out.println("Match is draw");
                break;
            }

            turn = 1-turn;
        }

        System.out.println("********  GAME END **********");

    }

}
