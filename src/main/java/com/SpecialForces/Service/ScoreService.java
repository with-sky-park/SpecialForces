package com.SpecialForces.Service;
import java.sql.SQLException;

import com.SpecialForces.DAO.*;
public class ScoreService {
	public static String pullupScore() throws SQLException {
		String message = "";
		int reps;
		double score;
		PullupDAO pullup = new PullupDAO();
		
		reps = pullup.realReps();
		if(reps <= 3) {
			score = 3.5;
		} else if (reps == 4){
			score = 4.0;
		} else if (reps == 5){
			score = 4.5;
		} else if (reps == 6){
			score = 5.0;
		} else if (reps == 7){
			score = 5.5;
		} else if (reps == 8){
			score = 6.0;
		} else if (reps == 9){
			score = 6.5;
		} else if (reps == 10){
			score = 7.0;
		} else if (reps == 11){
			score = 7.5;
		} else {
			score = 8.0;
		}
		message = "["+ score + "점]";
		return message;
	}
	
	public static String pushupScore(String gender) throws SQLException {
		String message = "";
		int reps;
		double score;
		PushupDAO pushup = new PushupDAO();
		
		reps = pushup.realReps();
		if(gender.equals("man")) {
			if(reps <= 47) {
				score = 3.5;
			} else if (reps <= 50){
				score = 4.0;
			} else if (reps <= 53){
				score = 4.5;
			} else if (reps <= 56){
				score = 5.0;
			} else if (reps <= 59){
				score = 5.5;
			} else if (reps <= 62){
				score = 6.0;
			} else if (reps <= 65){
				score = 6.5;
			} else if (reps <= 68){
				score = 7.0;
			} else if (reps <= 71){
				score = 7.5;
			} else {
				score = 8.0;
			}
		} else {
			if(reps <= 22) {
				score = 3.5;
			} else if (reps == 23){
				score = 4.0;
			} else if (reps == 24){
				score = 4.5;
			} else if (reps == 25){
				score = 5.0;
			} else if (reps == 26){
				score = 5.5;
			} else if (reps <= 28){
				score = 6.0;
			} else if (reps <= 30){
				score = 6.5;
			} else if (reps <= 32){
				score = 7.0;
			} else if (reps <= 34){
				score = 7.5;
			} else {
				score = 8.0;
			}
		}
		
		message= "["+ score + "점]";
		return message;
	}
	
	public static String situpScore(String gender) throws SQLException {
		String message = "";
		int reps;
		double score;
		SitupDAO situp = new SitupDAO();
		
		reps = situp.realReps();
		if(gender.equals("man")) {
			if(reps <= 61) {
				score = 3.5;
			} else if (reps <= 64){
				score = 4.0;
			} else if (reps <= 67){
				score = 4.5;
			} else if (reps <= 70){
				score = 5.0;
			} else if (reps <= 73){
				score = 5.5;
			} else if (reps <= 76){
				score = 6.0;
			} else if (reps <= 79){
				score = 6.5;
			} else if (reps <= 82){
				score = 7.0;
			} else if (reps <= 85){
				score = 7.5;
			} else {
				score = 8.0;
			}
		} else {
			if(reps <= 46) {
				score = 3.5;
			} else if (reps <= 49){
				score = 4.0;
			} else if (reps <= 52){
				score = 4.5;
			} else if (reps <= 55){
				score = 5.0;
			} else if (reps <= 58){
				score = 5.5;
			} else if (reps <= 61){
				score = 6.0;
			} else if (reps <= 64){
				score = 6.5;
			} else if (reps <= 67){
				score = 7.0;
			} else if (reps <= 70){
				score = 7.5;
			} else {
				score = 8.0;
			}
		}
		
		message= "["+ score + "점]";
		return message;
	}
	
	public static String running240mScore(String gender) throws SQLException {
		double score = 0.0;
		String message = "";
		int seconds = 0;
		Running240mDAO running240m = new Running240mDAO();
		
		seconds = running240m.realSeconds();
		if (gender.equals("man")) {
			if(seconds >= 96) {
				score = 3.5;
			} else if(seconds >= 92) {
				score = 4.0;
			} else if(seconds >= 87) {
				score = 4.5;
			} else if(seconds >= 82) {
				score = 5.0;
			} else if(seconds >= 77) {
				score = 5.5;
			} else if(seconds >= 72) {
				score = 6.0;
			} else if(seconds >= 67) {
				score = 6.5;
			} else if(seconds >= 62) {
				score = 7.0;
			} else if(seconds >= 57) {
				score = 7.5;
			} else {
				score = 8.0;
			}
		} else {
			if(seconds >= 122) {
				score = 3.5;
			} else if(seconds >= 116) {
				score = 4.0;
			} else if(seconds >= 110) {
				score = 4.5;
			} else if(seconds >= 104) {
				score = 5.0;
			} else if(seconds >= 98) {
				score = 5.5;
			} else if(seconds >= 92) {
				score = 6.0;
			} else if(seconds >= 85) {
				score = 6.5;
			} else if(seconds >= 78) {
				score = 7.0;
			} else if(seconds >= 71) {
				score = 7.5;
			} else {
				score = 8.0;
			}
		}
		message= "["+ score + "점]";
		return message;
	}
	
	public static String running3kmScore(String gender) throws SQLException {
		double score = 0.0;
		String message = "";
		int seconds = 0;
		Running3kmDAO running3km = new Running3kmDAO();
		
		seconds = running3km.realSeconds();
		if (gender.equals("man")) {
			if(seconds >= 937) {
				score = 3.5;
			} else if(seconds >= 913) {
				score = 4.0;
			} else if(seconds >= 889) {
				score = 4.5;
			} else if(seconds >= 866) {
				score = 5.0;
			} else if(seconds >= 843) {
				score = 5.5;
			} else if(seconds >= 820) {
				score = 6.0;
			} else if(seconds >= 797) {
				score = 6.5;
			} else if(seconds >= 774) {
				score = 7.0;
			} else if(seconds >= 751) {
				score = 7.5;
			} else {
				score = 8.0;
			}
		} else {
			if(seconds >= 1124) {
				score = 3.5;
			} else if(seconds >= 1096) {
				score = 4.0;
			} else if(seconds >= 1069) {
				score = 4.5;
			} else if(seconds >= 1041) {
				score = 5.0;
			} else if(seconds >= 1013) {
				score = 5.5;
			} else if(seconds >= 985) {
				score = 6.0;
			} else if(seconds >= 957) {
				score = 6.5;
			} else if(seconds >= 929) {
				score = 7.0;
			} else if(seconds >= 901) {
				score = 7.5;
			} else {
				score = 8.0;
			}
		}
		message= "["+ score + "점]";
		return message;
	}
}
