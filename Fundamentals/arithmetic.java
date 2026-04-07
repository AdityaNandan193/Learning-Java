 class arithmetic
{
    public static void main(String args[])
    {
        int a = 5;
        int b = 8;
        int sum = a+b;
        System.out.println(sum);
        System.out.println(a-b);
        System.out.println(a*b);
        System.out.println(a/b);
        
        int num = 9;
        // int result = num++; 
        // what happens in post increment that value is fetched first and then increment is done 
        int result = ++num;
        System.out.println(result);
        // and what happened in pre increment is that value is increased before fetching the data

    }

    /*
        # Relational Operators in Java

Relational operators are used to compare two values and return a boolean (`true` or `false`).

## The 6 Relational Operators

| Operator | Name | Example | Meaning |
|----------|------|---------|---------|
| `==` | Equal to | `a == b` | Returns `true` if a equals b |
| `!=` | Not equal to | `a != b` | Returns `true` if a is not equal to b |
| `<` | Less than | `a < b` | Returns `true` if a is less than b |
| `>` | Greater than | `a > b` | Returns `true` if a is greater than b |
| `<=` | Less than or equal to | `a <= b` | Returns `true` if a is less than or equal to b |
| `>=` | Greater than or equal to | `a >= b` | Returns `true` if a is greater than or equal to b |

## Examples

```java
int a = 5;
int b = 8;

System.out.println(a == b);  // false
System.out.println(a != b);  // true
System.out.println(a < b);   // true
System.out.println(a > b);   // false
System.out.println(a <= b);  // true
System.out.println(a >= b);  // false
```

## Key Points

- **Used in conditionals**: Commonly used in `if`, `while`, `for` statements to make decisions
- **Return boolean**: Always returns `true` or `false`
- **Works with all primitives**: Numbers, characters, booleans
- **For objects**: Use `.equals()` method instead of `==` (which checks reference, not value)

## In Your Code Context

```java
if (a > b) {
    System.out.println(a + " is greater than " + b);
} else if (a < b) {
    System.out.println(a + " is less than " + b);
} else {
    System.out.println(a + " equals " + b);
}
```

Similar code found with 1 license type





    */

    
}