package edu.brandeis.cosi103a.ip1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Represents a deck of cards in the Dominion game.
 * A Deck can be used as the shared supply, a player's draw pile, discard pile, or hand.
 * Provides operations for shuffling, drawing, adding, and removing cards.
 */
public class Deck {
    private List<Card> cards;
    private Random random;

    /**
     * Constructs an empty Deck.
     */
    public Deck() {
        this.cards = new ArrayList<>();
        this.random = new Random();
    }

    /**
     * Constructs a Deck with a specified Random instance (useful for testing).
     * Allows deterministic shuffling when needed.
     *
     * @param random the Random instance to use for shuffling
     */
    public Deck(Random random) {
        this.cards = new ArrayList<>();
        this.random = random;
    }

    /**
     * Adds a card to the deck.
     *
     * @param card the card to add
     */
    public void add(Card card) {
        if (card != null) {
            cards.add(card);
        }
    }

    /**
     * Removes and returns a card from the deck at the specified index.
     *
     * @param index the index of the card to remove
     * @return the removed card
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    public Card remove(int index) {
        if (index < 0 || index >= cards.size()) {
            throw new IndexOutOfBoundsException("Invalid card index: " + index);
        }
        return cards.remove(index);
    }

    /**
     * Removes and returns the top card from the deck (last card added).
     * This simulates drawing from the top of a deck.
     *
     * @return the top card, or null if the deck is empty
     */
    public Card drawTop() {
        if (cards.isEmpty()) {
            return null;
        }
        return cards.remove(cards.size() - 1);
    }

    /**
     * Returns the top card from the deck without removing it.
     *
     * @return the top card, or null if the deck is empty
     */
    public Card peekTop() {
        if (cards.isEmpty()) {
            return null;
        }
        return cards.get(cards.size() - 1);
    }

    /**
     * Returns the number of cards in the deck.
     *
     * @return the size of the deck
     */
    public int size() {
        return cards.size();
    }

    /**
     * Checks if the deck is empty.
     *
     * @return true if the deck contains no cards, false otherwise
     */
    public boolean isEmpty() {
        return cards.isEmpty();
    }

    /**
     * Shuffles the deck using the internal Random instance.
     */
    public void shuffle() {
        Collections.shuffle(cards, random);
    }

    /**
     * Returns a card at the specified index without removing it.
     *
     * @param index the index of the card
     * @return the card at the specified index
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    public Card get(int index) {
        if (index < 0 || index >= cards.size()) {
            throw new IndexOutOfBoundsException("Invalid card index: " + index);
        }
        return cards.get(index);
    }

    /**
     * Returns a list containing all cards in this deck.
     * The returned list is a copy, so modifications to it don't affect the deck.
     *
     * @return a copy of the cards in this deck
     */
    public List<Card> getAllCards() {
        return new ArrayList<>(cards);
    }

    /**
     * Clears all cards from the deck.
     */
    public void clear() {
        cards.clear();
    }

    /**
     * Sets the Random instance for this deck (useful for testing with deterministic shuffling).
     *
     * @param random the Random instance to use for shuffling
     */
    public void setRandom(Random random) {
        this.random = random;
    }

    /**
     * Returns a string representation of the deck.
     *
     * @return a string listing all cards in the deck
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < cards.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(cards.get(i).getName());
        }
        sb.append("]");
        return sb.toString();
    }
}
