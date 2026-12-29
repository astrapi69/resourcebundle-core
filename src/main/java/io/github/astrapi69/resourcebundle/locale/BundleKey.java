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
package io.github.astrapi69.resourcebundle.locale;

import java.io.Serializable;
import java.util.Locale;
import java.util.Objects;

/**
 * The class {@link BundleKey}.
 *
 * Written out from what Lombok's {@code @Getter}, {@code @Setter}, {@code @EqualsAndHashCode},
 * {@code @ToString}, {@code @NoArgsConstructor}, {@code @AllArgsConstructor} and
 * {@code @Builder(toBuilder = true)} generated, so that every generated member carries its Javadoc;
 * the members, their signatures and the texts of {@link #toString()} are the ones Lombok generated
 */
public class BundleKey implements Serializable
{
	/** The serialVersionUID. */
	private static final long serialVersionUID = 5908869747802483688L;

	/** The base name of the resource bundle. */
	private String baseName;

	/** The locale of the resource bundle. */
	private Locale locale;

	/** The key to look up in the resource bundle. */
	private ResourceBundleKey resourceBundleKey;

	/**
	 * Instantiates a new {@link BundleKey} without any values
	 */
	public BundleKey()
	{
	}

	/**
	 * Instantiates a new {@link BundleKey} with the given values
	 *
	 * @param baseName
	 *            the base name of the resource bundle
	 * @param locale
	 *            the locale of the resource bundle
	 * @param resourceBundleKey
	 *            the key to look up in the resource bundle
	 */
	public BundleKey(final String baseName, final Locale locale,
		final ResourceBundleKey resourceBundleKey)
	{
		this.baseName = baseName;
		this.locale = locale;
		this.resourceBundleKey = resourceBundleKey;
	}

	/**
	 * Creates a new builder without any values
	 *
	 * @return the new builder
	 */
	public static BundleKey.BundleKeyBuilder builder()
	{
		return new BundleKey.BundleKeyBuilder();
	}

	/**
	 * Creates a new builder that starts with the values of this object
	 *
	 * @return the new builder
	 */
	public BundleKey.BundleKeyBuilder toBuilder()
	{
		return new BundleKey.BundleKeyBuilder().baseName(this.baseName).locale(this.locale)
			.resourceBundleKey(this.resourceBundleKey);
	}

	/**
	 * Gets the base name of the resource bundle
	 *
	 * @return the base name of the resource bundle
	 */
	public String getBaseName()
	{
		return this.baseName;
	}

	/**
	 * Gets the locale of the resource bundle
	 *
	 * @return the locale of the resource bundle
	 */
	public Locale getLocale()
	{
		return this.locale;
	}

	/**
	 * Gets the key to look up in the resource bundle
	 *
	 * @return the key to look up in the resource bundle
	 */
	public ResourceBundleKey getResourceBundleKey()
	{
		return this.resourceBundleKey;
	}

	/**
	 * Sets the base name of the resource bundle
	 *
	 * @param baseName
	 *            the base name of the resource bundle
	 */
	public void setBaseName(final String baseName)
	{
		this.baseName = baseName;
	}

	/**
	 * Sets the locale of the resource bundle
	 *
	 * @param locale
	 *            the locale of the resource bundle
	 */
	public void setLocale(final Locale locale)
	{
		this.locale = locale;
	}

	/**
	 * Sets the key to look up in the resource bundle
	 *
	 * @param resourceBundleKey
	 *            the key to look up in the resource bundle
	 */
	public void setResourceBundleKey(final ResourceBundleKey resourceBundleKey)
	{
		this.resourceBundleKey = resourceBundleKey;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public boolean equals(final Object o)
	{
		if (o == this)
			return true;
		if (!(o instanceof BundleKey))
			return false;
		final BundleKey other = (BundleKey)o;
		if (!other.canEqual(this))
			return false;
		if (!Objects.equals(this.getBaseName(), other.getBaseName()))
			return false;
		if (!Objects.equals(this.getLocale(), other.getLocale()))
			return false;
		if (!Objects.equals(this.getResourceBundleKey(), other.getResourceBundleKey()))
			return false;
		return true;
	}

	/**
	 * Tells whether the given object may be equal to this one: a subclass that adds state overrides
	 * it, so that {@link #equals(Object)} stays symmetric
	 *
	 * @param other
	 *            the object to compare with
	 * @return true if the given object is a {@link BundleKey}
	 */
	protected boolean canEqual(final Object other)
	{
		return other instanceof BundleKey;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public int hashCode()
	{
		final int prime = 59;
		int hash = 1;
		hash = hash * prime + (this.getBaseName() == null ? 43 : this.getBaseName().hashCode());
		hash = hash * prime + (this.getLocale() == null ? 43 : this.getLocale().hashCode());
		hash = hash * prime
			+ (this.getResourceBundleKey() == null ? 43 : this.getResourceBundleKey().hashCode());
		return hash;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String toString()
	{
		return "BundleKey(baseName=" + this.getBaseName() + ", locale=" + this.getLocale()
			+ ", resourceBundleKey=" + this.getResourceBundleKey() + ")";
	}

	/**
	 * The builder of a {@link BundleKey}
	 */
	public static class BundleKeyBuilder
	{

		/** The base name of the resource bundle. */
		private String baseName;

		/** The locale of the resource bundle. */
		private Locale locale;

		/** The key to look up in the resource bundle. */
		private ResourceBundleKey resourceBundleKey;

		BundleKeyBuilder()
		{
		}

		/**
		 * Sets the base name of the resource bundle
		 *
		 * @param baseName
		 *            the base name of the resource bundle
		 * @return {@code this}
		 */
		public BundleKey.BundleKeyBuilder baseName(final String baseName)
		{
			this.baseName = baseName;
			return this;
		}

		/**
		 * Sets the locale of the resource bundle
		 *
		 * @param locale
		 *            the locale of the resource bundle
		 * @return {@code this}
		 */
		public BundleKey.BundleKeyBuilder locale(final Locale locale)
		{
			this.locale = locale;
			return this;
		}

		/**
		 * Sets the key to look up in the resource bundle
		 *
		 * @param resourceBundleKey
		 *            the key to look up in the resource bundle
		 * @return {@code this}
		 */
		public BundleKey.BundleKeyBuilder resourceBundleKey(
			final ResourceBundleKey resourceBundleKey)
		{
			this.resourceBundleKey = resourceBundleKey;
			return this;
		}

		/**
		 * Builds a new {@link BundleKey} with the values given to this builder
		 *
		 * @return the new {@link BundleKey}
		 */
		public BundleKey build()
		{
			return new BundleKey(this.baseName, this.locale, this.resourceBundleKey);
		}

		/**
		 * {@inheritDoc}
		 */
		@Override
		public String toString()
		{
			return "BundleKey.BundleKeyBuilder(baseName=" + this.baseName + ", locale="
				+ this.locale + ", resourceBundleKey=" + this.resourceBundleKey + ")";
		}
	}
}
