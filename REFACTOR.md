# Refactor notes

Task 2 rebuilds the Task 1 register as objects. The behaviour is identical:
add, list, search, delete and summary work exactly as before.

## Three things that got easier

1. **Deleting keeps the data in sync.** In Task 1, a delete needed two calls,
   `names.remove(index)` and `values.remove(index)`, and forgetting one would
   have broken the lists. Now one `Item` holds both fields, so
   `ItemService.delete` does a single `items.remove(index)`.

2. **`Main` no longer touches the data.** All list logic lives in
   `ItemService`, and `Main` only reads input and prints. If I change how the
   items are stored, only `ItemService` needs to change.

3. **Results carry the whole record.** In Task 1, finding the highest value
   meant `indexOfMax` and then a lookup in `names`. Now `highest()` returns an
   `Item`, so the name and value arrive together. `toString()` on `Item` also
   gives one place that decides how a record is printed.

## One thing that got harder

1. **More files and more code for the same behaviour.** Task 1 was one file.
   Now I have to move between `Main`, `ItemService` and `Item` to follow a
   single action, and I have to pass `service` into every `Main` method.
   For a small app like this, that is extra structure for no new features.

## Note on the domain

I did not receive a variant digit or domain from Crunchy Code, so the domain
class is a neutral `Item` (name and value). It can be renamed to the assigned
domain with an IDE rename once it is known.