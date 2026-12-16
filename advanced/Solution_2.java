// https://www.hackerrank.com/challenges/java-reflection-attributes/problem?isFullScreen=true

import java.lang.reflect.*;
import java.util.*;

class Student{
	void ahqym (){}
	void amftc (){}
	void anotherfunction (){}
	void atcks (){}
	void bwkbd (){}
	void cfwyc (){}
	void cmkxa (){}
	void dnpym (){}
	void dnqvo (){}
	void dvvwq (){}
	void ehjdm (){}
	void elyed (){}
	void fmyce (){}
	void getEmail (){}
	void getId (){}
	void getName (){}
	void ghtlj (){}
	void hluvb (){}
	void isqdf (){}
	void iwhtf (){}
	void jmopy (){}
	void jnskt (){}
	void kbjlt (){}
	void kgwku (){}
	void khuag (){}
	void levtp (){}
	void mcgme (){}
	void migyc (){}
	void moebl (){}
	void nixhb (){}
	void odyqp (){}
	void ogvdl (){}
	void ormim (){}
	void piwro (){}
	void plaob (){}
	void pnruo (){}
	void pqfct (){}
	void ptrup (){}
	void pvgyp (){}
	void qthde (){}
	void rmjig (){}
	void setEmail (){}
	void setId (){}
	void setName (){}
	void sumvl (){}
	void tkbpp (){}
	void tntpj (){}
	void toxdp (){}
	void twyfa (){}
	void uccfq (){}
	void ujxei (){}
	void vhxoi (){}
	void viwuu (){}
	void viyog (){}
	void whjtj (){}
	void ytijy (){}
}

public class Solution_2 {
    public static void main(String[] args) throws ClassNotFoundException, ExceptionInInitializerError {
        Class<?> c = Class.forName("Student");
        ArrayList<String> methods = new ArrayList<>();
        for (Method method: c.getDeclaredMethods()) {
            String name = method.toString().split("throws")[0].split("\\(")[0];
            String[] splits = name.split("\\.");
            name = splits[splits.length - 1];
            methods.add(name);
        }
        methods.sort(null);
        for (String method:methods) {
            System.out.println(method);
        }

    }
}
