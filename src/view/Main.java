package view;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;


public class Main {
	public static Input input = new Input();
	public static PrintTable printTable = new PrintTable();
	
	public static String decimalToBinary(int dec) {
		String bin = "";
		while(dec != 1) {
			bin = (dec%2) + bin;
			dec = dec/2;
		}
		return 1+bin;
	}
	public static String playPingPong(int decimal, int position) {
		StringBuilder binary = new StringBuilder(decimalToBinary(decimal));
		List<String> headers = new LinkedList<>();
		List<String> rows = new LinkedList<>();
		headers.add("Binary - "+binary);
		boolean isRight = true;
		int pointer = position-1;
		List<String> outList = List.of("Out");
		List<String> winList = List.of("Win");
		if(pointer>=binary.length()) {
			return printTable.getTable(new LinkedList<>(), outList);
		}
		if(binary.charAt(pointer) == '1') {
			return printTable.getTable(new LinkedList<>(), outList);
		}
		pointer++;
		while(pointer >=0 && pointer < binary.length()) {
			if(isRight) {
				if(binary.charAt(pointer)=='1') {
					isRight=false;
					binary.setCharAt(pointer, '0');
					rows.add(binary.substring(0,pointer)+"x"+binary.substring(pointer+1));
					pointer--;
					continue;
				}
				pointer++;
			}else {
				if(binary.charAt(pointer)=='1') {
					isRight=true;
					binary.setCharAt(pointer, '0');
					rows.add(binary.substring(0,pointer)+"x"+binary.substring(pointer+1));
					pointer++;
					continue;
				}
				pointer--;
			}
		}
		if(binary.toString().contains("1")) {
			return printTable.getTable(headers, rows)+"\n"+printTable.getTable(new LinkedList<>(), outList);
		}else {
			return printTable.getTable(headers, rows)+"\n"+printTable.getTable(new LinkedList<>(), winList);
		}
	}
	
	public static ArrayList<Integer> findWinningPositions(int decimal) {
		String binary = decimalToBinary(decimal);
		System.out.println(binary);
		ArrayList<Integer> winningPositions = new ArrayList<>();
		for(int i=0; i<binary.length();i++) {
			if(checkIsWin(binary, i)) {
				winningPositions.add(i+1);
			}
		}
		return winningPositions;
	}
	
	public static boolean checkIsWin(String binary, int position) {
		if(binary.charAt(position)=='1') {
			return false;
		}
		int beforeCount = find1sCount(binary.substring(0, position));
		int afterCount = find1sCount(binary.substring(position+1));
		System.out.println("Binary: "+binary+"  Postion: "+(position+1));
		System.out.println("Left: "+beforeCount+" Right: "+afterCount);
		if(beforeCount == afterCount) {
			return true;
		}else {
			return false;
		}
	}
	
	public static int find1sCount(String binary) {
		int count = 0;
		for(int i=0; i<binary.length(); i++) {
			if(binary.charAt(i) == '1') {
				count++;
			}
		}
		return count;
	}
	
	public static void main(String[] args) {
//		System.out.println(playPingPong(215, 5));
//		System.out.println(findWinningPositions(215));
		while(true) {
			int number = input.nextInt("Enter the number to start: ");
			List<String> headers = new LinkedList<>();
			List<String> rows = new LinkedList<>();
			headers.add("PING PONG GAME");
			headers.add("Options for Number - "+number);
			rows.add("1. Play Game");
			rows.add("2. Find the winning position");
			rows.add("3. Exit");
			while(true) {
				System.out.println(printTable.getTable(headers, rows));
				int option = input.nextInt("Enter the option: ");
				switch(option) {
				case 1->{
					int position = input.nextInt("Enter the position of the ball: ");
					System.out.println(playPingPong(number, position));
				}
				case 2->{
					System.out.println("Winning Positions: "+findWinningPositions(number));
				}
				case 3->{
					System.out.println("Exiting...");
					break;
				}
				default->{
					System.out.println("Invalid Input");
				}
				}
			}
		}
	}
}
