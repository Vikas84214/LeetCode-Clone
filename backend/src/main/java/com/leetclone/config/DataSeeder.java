Now the data seeder, backend Dockerfile, and docker-compose:
Action: file_editor create /app/leetcode-clone/backend/src/main/java/com/leetclone/config/DataSeeder.java --file-text "package com.leetclone.config;

import com.leetclone.entity.*;
import com.leetclone.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final ProblemRepository problemRepository;
    private final TestCaseRepository testCaseRepository;
    private final UserRepository userRepository;
    private final ContestRepository contestRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (problemRepository.count() > 0) return;

        // Admin user
        if (!userRepository.existsByEmail(\"admin@leetclone.dev\")) {
            userRepository.save(User.builder()
                    .username(\"admin\")
                    .email(\"admin@leetclone.dev\")
                    .password(passwordEncoder.encode(\"admin123\"))
                    .role(\"ADMIN\")
                    .rating(1500)
                    .totalSolved(0)
                    .build());
        }
        // Demo user
        if (!userRepository.existsByEmail(\"demo@leetclone.dev\")) {
            userRepository.save(User.builder()
                    .username(\"demo\")
                    .email(\"demo@leetclone.dev\")
                    .password(passwordEncoder.encode(\"demo123\"))
                    .role(\"USER\")
                    .rating(1200)
                    .totalSolved(0)
                    .build());
        }

        // Problem 1: Two Sum (simplified I/O: read two lines: array csv, target)
        Problem p1 = problemRepository.save(Problem.builder()
                .title(\"Two Sum\")
                .difficulty(\"EASY\")
                .tags(\"array,hash-table\")
                .description(\"Given an array of integers `nums` and an integer `target`, return the indices of the two numbers such that they add up to `target`.\n\n\" +
                        \"**Input format:**\nLine 1: comma-separated integers (the array)\nLine 2: target integer\n\n\" +
                        \"**Output format:**\nTwo indices separated by a space.\n\n**Example:**\nInput:\n```\n2,7,11,15\n9\n```\nOutput:\n```\n0 1\n```\")
                .starterCodePython(\"# Read input\nnums = list(map(int, input().split(',')))\ntarget = int(input())\n\n# Your code here\nseen = {}\nfor i, n in enumerate(nums):\n    if target - n in seen:\n        print(seen[target - n], i)\n        break\n    seen[n] = i\n\")
                .starterCodeJava(\"import java.util.*;\npublic class Main {\n    public static void main(String[] args) {\n        Scanner sc = new Scanner(System.in);\n        String[] parts = sc.nextLine().split(\\",\\");\n        int[] nums = new int[parts.length];\n        for (int i = 0; i < parts.length; i++) nums[i] = Integer.parseInt(parts[i].trim());\n        int target = Integer.parseInt(sc.nextLine().trim());\n        Map<Integer,Integer> seen = new HashMap<>();\n        for (int i = 0; i < nums.length; i++) {\n            if (seen.containsKey(target - nums[i])) {\n                System.out.println(seen.get(target - nums[i]) + \\" \\" + i);\n                return;\n            }\n            seen.put(nums[i], i);\n        }\n    }\n}\n\")
                .starterCodeCpp(\"#include <bits/stdc++.h>\nusing namespace std;\nint main(){\n    string line; getline(cin, line);\n    vector<int> nums; stringstream ss(line); string tok;\n    while(getline(ss, tok, ',')) nums.push_back(stoi(tok));\n    int target; cin >> target;\n    unordered_map<int,int> seen;\n    for (int i = 0; i < (int)nums.size(); ++i) {\n        if (seen.count(target - nums[i])) { cout << seen[target - nums[i]] << \\" \\" << i; return 0; }\n        seen[nums[i]] = i;\n    }\n}\n\")
                .starterCodeJs(\"const lines = require('fs').readFileSync(0,'utf8').split('\\n');\nconst nums = lines[0].split(',').map(Number);\nconst target = parseInt(lines[1]);\nconst seen = new Map();\nfor (let i = 0; i < nums.length; i++) {\n  if (seen.has(target - nums[i])) { console.log(seen.get(target - nums[i]) + ' ' + i); process.exit(0); }\n  seen.set(nums[i], i);\n}\n\")
                .build());
        testCaseRepository.saveAll(List.of(
                TestCase.builder().problem(p1).input(\"2,7,11,15\n9\").expectedOutput(\"0 1\").isSample(true).build(),
                TestCase.builder().problem(p1).input(\"3,2,4\n6\").expectedOutput(\"1 2\").isSample(true).build(),
                TestCase.builder().problem(p1).input(\"3,3\n6\").expectedOutput(\"0 1\").isSample(false).build()
        ));

        // Problem 2: Reverse String
        Problem p2 = problemRepository.save(Problem.builder()
                .title(\"Reverse String\")
                .difficulty(\"EASY\")
                .tags(\"string,two-pointers\")
                .description(\"Given a string `s`, print its reverse.\n\n**Input:** a single line containing the string.\n**Output:** the reversed string.\n\n**Example:**\nInput: `hello`\nOutput: `olleh`\")
                .starterCodePython(\"s = input()\nprint(s[::-1])\n\")
                .starterCodeJava(\"import java.util.*;\npublic class Main{ public static void main(String[] a){ Scanner sc=new Scanner(System.in); System.out.println(new StringBuilder(sc.nextLine()).reverse()); } }\n\")
                .starterCodeCpp(\"#include <bits/stdc++.h>\nusing namespace std;\nint main(){ string s; getline(cin,s); reverse(s.begin(),s.end()); cout<<s; }\n\")
                .starterCodeJs(\"const s = require('fs').readFileSync(0,'utf8').trim();\nconsole.log(s.split('').reverse().join(''));\n\")
                .build());
        testCaseRepository.saveAll(List.of(
                TestCase.builder().problem(p2).input(\"hello\").expectedOutput(\"olleh\").isSample(true).build(),
                TestCase.builder().problem(p2).input(\"leetcode\").expectedOutput(\"edocteel\").isSample(false).build()
        ));

        // Problem 3: Fibonacci
        Problem p3 = problemRepository.save(Problem.builder()
                .title(\"Nth Fibonacci Number\")
                .difficulty(\"MEDIUM\")
                .tags(\"dp,recursion,math\")
                .description(\"Given `n` (0 <= n <= 30), print the nth Fibonacci number where `fib(0)=0, fib(1)=1`.\n\n**Example:**\nInput: `10`\nOutput: `55`\")
                .starterCodePython(\"n = int(input())\na, b = 0, 1\nfor _ in range(n): a, b = b, a + b\nprint(a)\n\")
                .starterCodeJava(\"import java.util.*;\npublic class Main{ public static void main(String[] a){ int n=new Scanner(System.in).nextInt(); long x=0,y=1; for(int i=0;i<n;i++){ long t=x+y; x=y; y=t; } System.out.println(x); } }\n\")
                .starterCodeCpp(\"#include <bits/stdc++.h>\nusing namespace std;\nint main(){ int n; cin>>n; long long a=0,b=1; for(int i=0;i<n;i++){ long long t=a+b; a=b; b=t; } cout<<a; }\n\")
                .starterCodeJs(\"const n=parseInt(require('fs').readFileSync(0,'utf8'));let a=0n,b=1n;for(let i=0;i<n;i++){[a,b]=[b,a+b];}console.log(a.toString());\n\")
                .build());
        testCaseRepository.saveAll(List.of(
                TestCase.builder().problem(p3).input(\"0\").expectedOutput(\"0\").isSample(true).build(),
                TestCase.builder().problem(p3).input(\"10\").expectedOutput(\"55\").isSample(true).build(),
                TestCase.builder().problem(p3).input(\"20\").expectedOutput(\"6765\").isSample(false).build()
        ));

        // Problem 4: Palindrome Check
        Problem p4 = problemRepository.save(Problem.builder()
                .title(\"Palindrome Check\")
                .difficulty(\"EASY\")
                .tags(\"string\")
                .description(\"Given a string, print `true` if it is a palindrome, else `false`. Case-sensitive.\")
                .starterCodePython(\"s=input().strip()\nprint(str(s==s[::-1]).lower())\n\")
                .starterCodeJava(\"import java.util.*;\npublic class Main{ public static void main(String[] a){ String s=new Scanner(System.in).nextLine(); System.out.println(new StringBuilder(s).reverse().toString().equals(s)); } }\n\")
                .starterCodeCpp(\"#include <bits/stdc++.h>\nusing namespace std; int main(){ string s; getline(cin,s); string t=s; reverse(t.begin(),t.end()); cout<<(t==s?\\"true\\":\\"false\\"); }\n\")
                .starterCodeJs(\"const s=require('fs').readFileSync(0,'utf8').trim();console.log(String(s===s.split('').reverse().join('')));\n\")
                .build());
        testCaseRepository.saveAll(List.of(
                TestCase.builder().problem(p4).input(\"racecar\").expectedOutput(\"true\").isSample(true).build(),
                TestCase.builder().problem(p4).input(\"hello\").expectedOutput(\"false\").isSample(true).build()
        ));

        // Problem 5: FizzBuzz
        Problem p5 = problemRepository.save(Problem.builder()
                .title(\"FizzBuzz\")
                .difficulty(\"EASY\")
                .tags(\"math,simulation\")
                .description(\"Given `n`, print numbers 1..n, one per line. Multiples of 3 -> `Fizz`, multiples of 5 -> `Buzz`, both -> `FizzBuzz`.\")
                .starterCodePython(\"n=int(input())\nfor i in range(1,n+1):\n    if i%15==0: print('FizzBuzz')\n    elif i%3==0: print('Fizz')\n    elif i%5==0: print('Buzz')\n    else: print(i)\n\")
                .starterCodeJava(\"import java.util.*;\npublic class Main{ public static void main(String[] a){ int n=new Scanner(System.in).nextInt(); StringBuilder sb=new StringBuilder(); for(int i=1;i<=n;i++){ if(i%15==0)sb.append(\\"FizzBuzz\\"); else if(i%3==0)sb.append(\\"Fizz\\"); else if(i%5==0)sb.append(\\"Buzz\\"); else sb.append(i); sb.append('\\n'); } System.out.print(sb); } }\n\")
                .starterCodeCpp(\"#include <bits/stdc++.h>\nusing namespace std; int main(){ int n; cin>>n; for(int i=1;i<=n;i++){ if(i%15==0)cout<<\\"FizzBuzz\\"; else if(i%3==0)cout<<\\"Fizz\\"; else if(i%5==0)cout<<\\"Buzz\\"; else cout<<i; cout<<'\\n'; } }\n\")
                .starterCodeJs(\"const n=parseInt(require('fs').readFileSync(0,'utf8'));let o='';for(let i=1;i<=n;i++){o+=(i%15==0?'FizzBuzz':i%3==0?'Fizz':i%5==0?'Buzz':i)+'\\n';}process.stdout.write(o);\n\")
                .build());
        testCaseRepository.saveAll(List.of(
                TestCase.builder().problem(p5).input(\"5\").expectedOutput(\"1\n2\nFizz\n4\nBuzz\").isSample(true).build(),
                TestCase.builder().problem(p5).input(\"15\").expectedOutput(\"1\n2\nFizz\n4\nBuzz\nFizz\n7\n8\nFizz\nBuzz\n11\nFizz\n13\n14\nFizzBuzz\").isSample(false).build()
        ));

        // Sample contest
        Contest contest = Contest.builder()
                .title(\"Weekly Contest #1\")
                .description(\"Our very first weekly contest. Solve as many as you can!\")
                .startTime(Instant.now().minus(1, ChronoUnit.HOURS))
                .endTime(Instant.now().plus(6, ChronoUnit.HOURS))
                .problems(Set.of(p1, p3, p5))
                .build();
        contestRepository.save(contest);
    }
}
"
Observation: Create successful: /app/leetcode-clone/backend/src/main/java/com/leetclone/config/DataSeeder.java