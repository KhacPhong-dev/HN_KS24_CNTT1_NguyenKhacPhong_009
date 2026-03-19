package ra.entity;

import java.util.Scanner;

public class ChessPlayer {

        private String PlayerId;
        private String PlayerName;
        private int Age;
        private int Elo;

//    public inputData(Scanner scanner){
//    }
    public ChessPlayer(){}
    public ChessPlayer(String playerId,String PlayerName,int Age,int Elo){
        this.PlayerName = PlayerName;
        this.PlayerId= PlayerId;
        this.Elo= Elo;
        this.Age= Age;
    }
    public static void Player(String[] args){
        System.out.println("1.Tên của cờ thủ là: ");
        System.out.println("2.Mã của cờ thủ là: ");
        System.out.println("3.Tuổi của cờ thủ là: ");
        System.out.println("4.Elo của cờ thủ hiện tại là: ");
    }

}
