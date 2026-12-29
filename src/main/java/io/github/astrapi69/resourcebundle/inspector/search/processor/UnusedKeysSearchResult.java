/**
 * The MIT License
 *
 * Copyright (C) 2015 Asterios Raptis
 *
 * Permission is hereby granted, free of charge, to any person obtaining
 * a copy of this software and associated documentation files (the
 * "Software"), to deal in the Software without restriction, including
 * without limitation the rights to use, copy, modify, merge, publish,
 * distribute, sublicense, and/or sell copies of the Software, and to
 * permit persons to whom the Software is furnished to do so, subject to
 * the following conditions:
 *  *
 * The above copyright notice and this permission notice shall be
 * included in all copies or substantial portions of the Software.
 *  *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,
 * EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF
 * MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE
 * LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION
 * OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION
 * WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */
package io.github.astrapi69.resourcebundle.inspector.search.processor;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * The class {@link UnusedKeysSearchResult}.
 *
 * Written out from what Lombok's {@code @Getter}, {@code @Setter}, {@code @EqualsAndHashCode},
 * {@code @ToString}, {@code @NoArgsConstructor}, {@code @AllArgsConstructor} and
 * {@code @Builder(toBuilder = true)} generated, so that every generated member carries its Javadoc;
 * the members, their signatures and the texts of {@link #toString()} are the ones Lombok generated
 */
public class UnusedKeysSearchResult
{
	/** The unused keys. */
	private Set<String> unusedKeys;

	/**
	 * Instantiates a new {@link UnusedKeysSearchResult} with an empty collection as
	 * {@code unusedKeys}
	 */
	public UnusedKeysSearchResult()
	{
		this.unusedKeys = new HashSet<>();
	}

	/**
	 * Instantiates a new {@link UnusedKeysSearchResult} with the given values
	 *
	 * @param unusedKeys
	 *            the unused keys
	 */
	public UnusedKeysSearchResult(final Set<String> unusedKeys)
	{
		this.unusedKeys = unusedKeys;
	}

	/**
	 * Creates a new builder without any values
	 *
	 * @return the new builder
	 */
	public static UnusedKeysSearchResult.UnusedKeysSearchResultBuilder builder()
	{
		return new UnusedKeysSearchResult.UnusedKeysSearchResultBuilder();
	}

	/**
	 * Creates a new builder that starts with the values of this object
	 *
	 * @return the new builder
	 */
	public UnusedKeysSearchResult.UnusedKeysSearchResultBuilder toBuilder()
	{
		return new UnusedKeysSearchResult.UnusedKeysSearchResultBuilder()
			.unusedKeys(this.unusedKeys);
	}

	/**
	 * Gets the unused keys
	 *
	 * @return the unused keys
	 */
	public Set<String> getUnusedKeys()
	{
		return this.unusedKeys;
	}

	/**
	 * Sets the unused keys
	 *
	 * @param unusedKeys
	 *            the unused keys
	 */
	public void setUnusedKeys(final Set<String> unusedKeys)
	{
		this.unusedKeys = unusedKeys;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public boolean equals(final Object o)
	{
		if (o == this)
			return true;
		if (!(o instanceof UnusedKeysSearchResult))
			return false;
		final UnusedKeysSearchResult other = (UnusedKeysSearchResult)o;
		if (!other.canEqual(this))
			return false;
		if (!Objects.equals(this.getUnusedKeys(), other.getUnusedKeys()))
			return false;
		return true;
	}

	/**
	 * Tells whether the given object may be equal to this one: a subclass that adds state overrides
	 * it, so that {@link #equals(Object)} stays symmetric
	 *
	 * @param other
	 *            the object to compare with
	 * @return true if the given object is a {@link UnusedKeysSearchResult}
	 */
	protected boolean canEqual(final Object other)
	{
		return other instanceof UnusedKeysSearchResult;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public int hashCode()
	{
		final int prime = 59;
		int hash = 1;
		hash = hash * prime + (this.getUnusedKeys() == null ? 43 : this.getUnusedKeys().hashCode());
		return hash;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String toString()
	{
		return "UnusedKeysSearchResult(unusedKeys=" + this.getUnusedKeys() + ")";
	}

	/**
	 * The builder of a {@link UnusedKeysSearchResult}
	 */
	public static class UnusedKeysSearchResultBuilder
	{

		/** The unused keys. */
		private Set<String> unusedKeys;

		/** The flag if {@code unusedKeys} was given; if not, every build gets a new one. */
		private boolean unusedKeysGiven;

		UnusedKeysSearchResultBuilder()
		{
		}

		/**
		 * Sets the unused keys
		 *
		 * @param unusedKeys
		 *            the unused keys
		 * @return {@code this}
		 */
		public UnusedKeysSearchResult.UnusedKeysSearchResultBuilder unusedKeys(
			final Set<String> unusedKeys)
		{
			this.unusedKeys = unusedKeys;
			this.unusedKeysGiven = true;
			return this;
		}

		/**
		 * Builds a new {@link UnusedKeysSearchResult} with the values given to this builder
		 *
		 * @return the new {@link UnusedKeysSearchResult}
		 */
		public UnusedKeysSearchResult build()
		{
			return new UnusedKeysSearchResult(
				this.unusedKeysGiven ? this.unusedKeys : new HashSet<>());
		}

		/**
		 * {@inheritDoc}
		 */
		@Override
		public String toString()
		{
			return "UnusedKeysSearchResult.UnusedKeysSearchResultBuilder(unusedKeys$value="
				+ this.unusedKeys + ")";
		}
	}
}
