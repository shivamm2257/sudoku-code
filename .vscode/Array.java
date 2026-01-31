// import java.util.*;

// // is safe function creat
// public boolean isSafe(char[][]board, int row ,  int col, int number){
  
//   //row & col donno ek sath kr liye check phale col ko fix kr ke row ko iterate kiey fir col ko iterate kiye 
//   for(int i=0; i<board.length; i++){
//     if(board[i][col] == (char)(number + '0') ){
//       return false;
//     }
//     if(board[row][i] == (char)(number + '0')){
//       return false;
//     }
//   }
  
//   //grid  
//   // gird  ka starting point pata karna hai 
//   int startingRow = (row/3) * 3;
//   int startingCol = (col/3) * 3;

//   //ab sare ke sare row & col me ek ek kr ke jeyange and check krenege ki wo number exisst karta hai  ki ni
//   for(int i=startingRow; i<startingRow + 3; i++){ // row ke liye 
//     for(int j=startingCol; j<startingCol + 3; j++){ // col  ke liye
//       if(board[i][j]== (char)(number + '0')){
//         return false;
//       }

//     }

//   }
//   return true; 

// }

//  public boolean helper(char[][]board, int row, int col){

//   //base condition  
//   if(row == board.length){
//     return true; //means sara space fill ho chuka hia 
//   }

// //recursion me row and col ka position kya hoga>>>>>>>>
  
// int nrow = 0;
//   int ncol = 0;
//   if(col != board.length-1){
//     nrow = row;
//     ncol = col+1;
//   }else{
//     nrow = row+1; 
//     ncol = 0;
//   }


//        //koi v space empty nahi hai toh true  print hoga 

//    if(board[row][col] !=  '.'){
//     if(helper(board, nrow, ncol)){
//       return true;
//     }
//    }else{//nahi toh hum  ek ek kar ke number ko bhatane wale hai
//     for(int i=1; i<=9; i++){
//       if(isSafe(board,row,col,i)) { //kya safe hai board ke row&col wale space me bhatane wala number (i)
//         board[row][col] = (char)(i+'0'); //i integer hai and board chaarector type ka hai isliye char me type cast kar diye . i ke sath char type '0' jor diye hai
//         if(helper(board, nrow, ncol)) {  // place krne ke bad dhekna hai  return me truee hai 
//           return true;
//         } else{// ager true nahi aaya toh fir se space ko  null '.' kar denge.
//         board[row][col] = '.';

//         }
//       }   
//     }

//    }
//    return false;

// }
// public static solveSudoku(char[][]board){
  
// helper(board,0,0);
// }

import java.util.*;

public class Array {

  // isSafe function create
  // check karega ki given number (1-9) is row, col, 3x3 grid me already toh nahi hai
  public static boolean isSafe(char[][] board, int row, int col, int number){

    // row & col dono check kar rahe hai
    // ek baar col fix karke row me traverse
    // ek baar row fix karke col me traverse
    for(int i = 0; i < board.length; i++){
      if(board[i][col] == (char)(number + '0')){
        return false;
      }
      if(board[row][i] == (char)(number + '0')){
        return false;
      }
    }

    // grid check
    // pehle 3x3 grid ka starting point nikalte hai
    int startingRow = (row / 3) * 3;
    int startingCol = (col / 3) * 3;

    // ab us 3x3 grid ke andar check karenge
    for(int i = startingRow; i < startingRow + 3; i++){
      for(int j = startingCol; j < startingCol + 3; j++){
        if(board[i][j] == (char)(number + '0')){
          return false;
        }
      }
    }

    // agar kahin bhi number nahi mila, toh safe hai
    return true;
  }


  // helper function jo recursion + backtracking karega
  public static boolean helper(char[][] board, int row, int col){

    // base condition
    // agar row board ke bahar chali gayi matlab pura board fill ho chuka hai
    if(row == board.length){
      return true;
    }

    // next cell ka position nikal rahe hai
    int nrow = 0;
    int ncol = 0;

    if(col != board.length - 1){
      // same row me next column
      nrow = row;
      ncol = col + 1;
    } else {
      // next row, column = 0
      nrow = row + 1;
      ncol = 0;
    }

    // agar current cell already filled hai
    if(board[row][col] != '.'){
      // direct next cell pe chale jao
      return helper(board, nrow, ncol);
    }
    else {
      // agar cell empty hai toh 1 se 9 tak try karenge
      for(int i = 1; i <= 9; i++){

        // check karo kya i yahan safe hai
        if(isSafe(board, row, col, i)){

          // agar safe hai toh place kar do
          board[row][col] = (char)(i + '0');

          // ab next cell ke liye recursion call
          if(helper(board, nrow, ncol)){
            return true; // agar aage solution mil gaya toh wahi se true return
          }
          else {
            // warna backtracking: number hata do
            board[row][col] = '.';
          }
        }
      }
    }

    // agar koi bhi number fit nahi hua toh false
    return false;
  }


  // main solve function (LeetCode bhi yahi call karta hai)
  public static void solveSudoku(char[][] board){
    helper(board, 0, 0);
  }


  // board print karne ka function (sirf VS Code ke liye)
  public static void printBoard(char[][] board){
    for(int i = 0; i < 9; i++){
      for(int j = 0; j < 9; j++){
        System.out.print(board[i][j] + " ");
      }
      System.out.println();
    }
  }


  // main function (VS Code ke liye)
  public static void main(String[] args){

    char[][] board = {
      {'5','3','.','.','7','.','.','.','.'},
      {'6','.','.','1','9','5','.','.','.'},
      {'.','9','8','.','.','.','.','6','.'},
      {'8','.','.','.','6','.','.','.','3'},
      {'4','.','.','8','.','3','.','.','1'},
      {'7','.','.','.','2','.','.','.','6'},
      {'.','6','.','.','.','.','2','8','.'},
      {'.','.','.','4','1','9','.','.','5'},
      {'.','.','.','.','8','.','.','7','9'}
    };

    // solve sudoku
    solveSudoku(board);

    // print final board
    printBoard(board);
  }
}

