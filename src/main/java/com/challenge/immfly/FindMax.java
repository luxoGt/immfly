package com.challenge.immfly;

import org.flywaydb.core.internal.util.Pair;

import java.util.*;

public class FindMax {

    public Pair<Character, Integer> frequencySort(String s) {
        char[] result = new char[s.length()];
        Map<Character, Integer> freq = new HashMap<>();
        Character mostFreqCharacter = null;
        int frequencyMostFreqCharacter = 0;
        for(char character :s.toCharArray()) {
            freq.put(character, freq.getOrDefault(character, 0) + 1);
            int currentFreqCharacter = freq.get(character);
            if(currentFreqCharacter > frequencyMostFreqCharacter) {
                frequencyMostFreqCharacter = currentFreqCharacter;
                mostFreqCharacter = character;
            }
        }
        return Pair.of(mostFreqCharacter, frequencyMostFreqCharacter);
    }

    public String frequencySort3(String s) {
        int [] freq = new int[256];
        Character mostFreqCharacter = null;
        int mostOccurrence=0;
        for(Character c: s.toCharArray()) {
            freq[c]++;
            if(freq[c] > mostOccurrence) {
                mostOccurrence = freq[c];
                mostFreqCharacter = c;
            }
        }
        return mostFreqCharacter.toString();
    }



    public String sortByFrequency(String word){

        Map<Character, Integer> freqMap = new HashMap<>();
        PriorityQueue<Character> queue = new PriorityQueue((a, b) -> Integer.compare(freqMap.get(b), freqMap.get(a)));
        for(int i =0; i < word.length(); i++) {
            char c = word.charAt(i);
            freqMap.put(c, freqMap.getOrDefault(c,0)+1);
        }

        queue.addAll(freqMap.keySet());

        StringBuilder stringBuilder = new StringBuilder();
        while (!queue.isEmpty()) {
            char c = queue.poll();
            stringBuilder.append(String.valueOf(c).repeat(freqMap.get(c)));
        }

        return stringBuilder.toString();
    }


   /* public String frequencySort2(String s) {
        Map<Character, Integer> map = new HashMap<>();
        PriorityQueue<Character> pq =
                new PriorityQueue<>((a, b) -> Integer.compare(map.get(a), map.get(b));
        for (char c : s.toCharArray())
            map.put(c, map.getOrDefault(c, 0) + 1);


        pq.addAll(map.keySet());

        StringBuilder res = new StringBuilder();
        while (!pq.isEmpty()) {
            char c = pq.poll();
            res.append(String.valueOf(c).repeat(map.get(c)));
        }
        return res.toString();
    }*/

    public boolean anagram(String s, String t) {
        if(s.length()!=t.length()) {
            return false;
        }
        int[] freq = new int[256];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
            freq[t.charAt(i)]--;
        }

        for (int count : freq) {
            if (count != 0) {
                return false;
            }
        }

        return true;
    }


    public boolean isAnagram(String t, String s) {
        if(t.length()!= s.length()) {
            return false;
        }
        int [] frequencyCharacters = new int[256];

        for(int i = 0; i<s.length(); i++){
            frequencyCharacters[s.charAt(i)]++;
            frequencyCharacters[t.charAt(i)]--;
        }

        for(int frequencyChar: frequencyCharacters){
            if(frequencyChar!=0) {
                return false;
            }
        }

        return true;
    }
}
