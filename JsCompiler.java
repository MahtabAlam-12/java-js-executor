import org.graalvm.polyglot.*;

public class JsCompiler {

    public static void main(String[] args) {

        try (Context context = Context.create()) {

            // ================= USER JS CODE =================
            String userCode =
                // TC1: Odd Even
                "function isEven(n) { return n % 2 === 0; }" +

                // TC2: Triangle Pattern
                "function triangle(n) { let s=''; for(let i=1;i<=n;i++){ s += '*'.repeat(i)+'\\n'; } return s.trim(); }" +

                // TC3: Armstrong
                "function isArmstrong(n){ let sum=0, temp=n; while(temp>0){ let d=temp%10; sum += d*d*d; temp=Math.floor(temp/10);} return sum===n; }" +

                // TC4: Array Reverse
                "function reverseArray(arr){ return arr.reverse(); }" +

                // TC5: String Palindrome
                "function isPalindrome(str){ let s=str.toLowerCase(); return s === s.split('').reverse().join(''); }";

            // Load JS code
            context.eval("js", userCode);

            // ================= TEST CASES =================

            // TC1: Odd Even
            Value isEven = context.getBindings("js").getMember("isEven");
            System.out.println("TC1 Odd Even:");
            System.out.println(isEven.execute(4).asBoolean() == true ? "Pass ✅" : "Fail ❌");

            // TC2: Triangle
            Value triangle = context.getBindings("js").getMember("triangle");
            String triResult = triangle.execute(3).asString();
            String triExpected = "*\n**\n***";
            System.out.println("\nTC2 Triangle:");
            System.out.println(triResult.equals(triExpected) ? "Pass ✅" : "Fail ❌");

            // TC3: Armstrong
            Value arm = context.getBindings("js").getMember("isArmstrong");
            System.out.println("\nTC3 Armstrong:");
            System.out.println(arm.execute(153).asBoolean() ? "Pass ✅" : "Fail ❌");

            // TC4: Array Reverse
            Value rev = context.getBindings("js").getMember("reverseArray");
            Value resultArr = rev.execute(new int[]{1,2,3});
            System.out.println("\nTC4 Reverse Array:");
            System.out.println(
                resultArr.getArrayElement(0).asInt() == 3 ? "Pass ✅" : "Fail ❌"
            );

            // TC5: Palindrome
            Value pal = context.getBindings("js").getMember("isPalindrome");
            System.out.println("\nTC5 Palindrome:");
            System.out.println(pal.execute("madam").asBoolean() ? "Pass ✅" : "Fail ❌");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}