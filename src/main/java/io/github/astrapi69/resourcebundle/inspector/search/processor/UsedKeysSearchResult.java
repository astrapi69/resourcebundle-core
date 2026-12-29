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

import java.util.Objects;
import java.util.Properties;

/**
 * The Class UsedKeysSearchResult keeps the result from the search and the a reference from the
 * search model.
 *
 * Written out from what Lombok's {@code @Getter}, {@code @Setter}, {@code @EqualsAndHashCode},
 * {@code @ToString}, {@code @NoArgsConstructor}, {@code @AllArgsConstructor} and
 * {@code @Builder(toBuilder = true)} generated, so that every generated member carries its Javadoc;
 * the members, their signatures and the texts of {@link #toString()} are the ones Lombok generated
 */
public class UsedKeysSearchResult
{
	/** The model of the search. */
	private KeySearchBean searchModel;

	/** The used keys with their values. */
	private Properties used;

	/**
	 * Instantiates a new {@link UsedKeysSearchResult} with an empty collection as {@code used}
	 */
	public UsedKeysSearchResult()
	{
		this.used = new Properties();
	}

	/**
	 * Instantiates a new {@link UsedKeysSearchResult} with the given values
	 *
	 * @param searchModel
	 *            the model of the search
	 * @param used
	 *            the used keys with their values
	 */
	public UsedKeysSearchResult(final KeySearchBean searchModel, final Properties used)
	{
		this.searchModel = searchModel;
		this.used = used;
	}

	/**
	 * Creates a new builder without any values
	 *
	 * @return the new builder
	 */
	public static UsedKeysSearchResult.UsedKeysSearchResultBuilder builder()
	{
		return new UsedKeysSearchResult.UsedKeysSearchResultBuilder();
	}

	/**
	 * Creates a new builder that starts with the values of this object
	 *
	 * @return the new builder
	 */
	public UsedKeysSearchResult.UsedKeysSearchResultBuilder toBuilder()
	{
		return new UsedKeysSearchResult.UsedKeysSearchResultBuilder().searchModel(this.searchModel)
			.used(this.used);
	}

	/**
	 * Gets the model of the search
	 *
	 * @return the model of the search
	 */
	public KeySearchBean getSearchModel()
	{
		return this.searchModel;
	}

	/**
	 * Gets the used keys with their values
	 *
	 * @return the used keys with their values
	 */
	public Properties getUsed()
	{
		return this.used;
	}

	/**
	 * Sets the model of the search
	 *
	 * @param searchModel
	 *            the model of the search
	 */
	public void setSearchModel(final KeySearchBean searchModel)
	{
		this.searchModel = searchModel;
	}

	/**
	 * Sets the used keys with their values
	 *
	 * @param used
	 *            the used keys with their values
	 */
	public void setUsed(final Properties used)
	{
		this.used = used;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public boolean equals(final Object o)
	{
		if (o == this)
			return true;
		if (!(o instanceof UsedKeysSearchResult))
			return false;
		final UsedKeysSearchResult other = (UsedKeysSearchResult)o;
		if (!other.canEqual(this))
			return false;
		if (!Objects.equals(this.getSearchModel(), other.getSearchModel()))
			return false;
		if (!Objects.equals(this.getUsed(), other.getUsed()))
			return false;
		return true;
	}

	/**
	 * Tells whether the given object may be equal to this one: a subclass that adds state overrides
	 * it, so that {@link #equals(Object)} stays symmetric
	 *
	 * @param other
	 *            the object to compare with
	 * @return true if the given object is a {@link UsedKeysSearchResult}
	 */
	protected boolean canEqual(final Object other)
	{
		return other instanceof UsedKeysSearchResult;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public int hashCode()
	{
		final int prime = 59;
		int hash = 1;
		hash = hash * prime
			+ (this.getSearchModel() == null ? 43 : this.getSearchModel().hashCode());
		hash = hash * prime + (this.getUsed() == null ? 43 : this.getUsed().hashCode());
		return hash;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String toString()
	{
		return "UsedKeysSearchResult(searchModel=" + this.getSearchModel() + ", used="
			+ this.getUsed() + ")";
	}

	/**
	 * The builder of a {@link UsedKeysSearchResult}
	 */
	public static class UsedKeysSearchResultBuilder
	{

		/** The model of the search. */
		private KeySearchBean searchModel;

		/** The used keys with their values. */
		private Properties used;

		/** The flag if {@code used} was given; if not, every build gets a new one. */
		private boolean usedGiven;

		UsedKeysSearchResultBuilder()
		{
		}

		/**
		 * Sets the model of the search
		 *
		 * @param searchModel
		 *            the model of the search
		 * @return {@code this}
		 */
		public UsedKeysSearchResult.UsedKeysSearchResultBuilder searchModel(
			final KeySearchBean searchModel)
		{
			this.searchModel = searchModel;
			return this;
		}

		/**
		 * Sets the used keys with their values
		 *
		 * @param used
		 *            the used keys with their values
		 * @return {@code this}
		 */
		public UsedKeysSearchResult.UsedKeysSearchResultBuilder used(final Properties used)
		{
			this.used = used;
			this.usedGiven = true;
			return this;
		}

		/**
		 * Builds a new {@link UsedKeysSearchResult} with the values given to this builder
		 *
		 * @return the new {@link UsedKeysSearchResult}
		 */
		public UsedKeysSearchResult build()
		{
			return new UsedKeysSearchResult(this.searchModel,
				this.usedGiven ? this.used : new Properties());
		}

		/**
		 * {@inheritDoc}
		 */
		@Override
		public String toString()
		{
			return "UsedKeysSearchResult.UsedKeysSearchResultBuilder(searchModel="
				+ this.searchModel + ", used$value=" + this.used + ")";
		}
	}
}
