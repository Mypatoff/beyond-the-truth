# Step 0.2: Java for someone who knows C#

Most of what you know carries over. This is what will trip you.

## The same, or nearly

Classes, interfaces, `if`, `for`, `switch`, exceptions, `var` for locals, generics at first sight.

## Different

| C# | Java | Watch out |
|---|---|---|
| `: Base, IThing` | `extends Base implements Thing` | Interfaces have no `I` in front |
| methods are not virtual unless you say | every method is virtual | `final` stops overriding; `@Override` makes the compiler check you did override |
| `internal` / `private` by default | visible to its own package by default | Say `public` or `private` on purpose |
| `readonly`, `const` | `final`, `static final` | A `final` list can still be changed |
| properties | none | Write `getName()` and `setName()`; a record gives `name()` |
| `==` compares strings by text | `==` asks "the very same object?" | Use `a.equals(b)` for strings and records. This is the classic mistake |
| `int` works as `List<int>` | `List<Integer>` | `int` is a bare number, `Integer` an object that can be `null` |
| `struct` | none | Everything but the simple types is a reference |
| generics exist at run time | types are erased | No `new T()`, no `typeof(T)`; you pass a `Class<T>` instead |
| `x => x * 2` | `x -> x * 2` | A lambda fills any interface with one method, such as `Function` or `Consumer` |
| LINQ `Where`, `Select`, `ToList` | `list.stream().filter().map().toList()` | A stream can be read only once |
| `using (var f = ...)` | `try (var f = ...)` | Same idea |
| no checked exceptions | some must be caught or declared with `throws` | The compiler insists, mostly around files |
| `string?` | `Optional<String>` as a return value | `null` still exists everywhere; NeoForge and Minecraft mark it `@Nullable` |
| `event` and `+=` | a method marked `@SubscribeEvent`, or a listener you register | You will meet this in step 0.6 |
| extension methods, operator overloading | none | A helper is an ordinary `static` method |

## Three of them, by example

```java
record Curse(String name, int needed) {}          // constructor, name(), needed(), equals, toString

List<String> names = List.of("Hunger", "Dread");  // cannot be changed
List<String> longer = names.stream()
        .filter(name -> name.length() > 5)
        .toList();

Optional<String> first = longer.stream().findFirst();
String shown = first.map(String::toUpperCase).orElse("none");  // String::toUpperCase is s -> s.toUpperCase()
```

## Exercises (yours)

They are in `mod/src/main/java/.../JavaExercises.java`. Log with `LOGGER.info("got {}", value)`, then `./gradlew runClient` and look in the terminal.

1. **Records.** Declare a record for a curse. Make two with the same values. Log what `==` says and what `equals` says, and say to yourself why.
2. **Streams.** From a list of curse names, log those that contain a space, in capital letters.
3. **Optional.** Write a method that takes a curse name and returns the rank it limits you to, as `Optional<Integer>`: 3 for Brood's Seal, 5 for Tether's Seal, nothing for the rest. Log both cases.
