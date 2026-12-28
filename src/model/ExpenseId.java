package model;

import java.util.Objects;

public final class ExpenseId {

    private final String id;

    // Constructor
    public ExpenseId(String id) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Expense ID cannot be empty");
        }

        this.id = id;
    }

    // Getter
    public String getId() {
        return id;
    }

    // Equality
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        ExpenseId other = (ExpenseId) obj;

        return id.equals(other.id);
    }

    // Hash code
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    // Display ID
    @Override
    public String toString() {
        return id;
    }
}