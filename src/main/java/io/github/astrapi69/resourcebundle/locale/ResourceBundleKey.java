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
import java.util.Arrays;
import java.util.Objects;

import lombok.NonNull;

/**
 * The class {@link ResourceBundleKey} represents a resource bundle key.
 *
 * Written out from what Lombok's {@code @Getter}, {@code @Setter}, {@code @EqualsAndHashCode},
 * {@code @ToString}, {@code @NoArgsConstructor}, {@code @AllArgsConstructor} and
 * {@code @Builder(toBuilder = true)} generated, so that every generated member carries its Javadoc;
 * the members, their signatures and the texts of {@link #toString()} are the ones Lombok generated
 */
public class ResourceBundleKey implements Serializable
{
	/** The serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** The value to take when the resource bundle has none for the key. */
	private String defaultValue;

	/** The key of the resource. */
	@NonNull
	private String key;

	/** The parameters for the placeholders of the value. */
	private Object[] parameters;

	/**
	 * Instantiates a new {@link ResourceBundleKey} without any values
	 */
	public ResourceBundleKey()
	{
	}

	/**
	 * Instantiates a new {@link ResourceBundleKey} with the given values
	 *
	 * @param defaultValue
	 *            the value to take when the resource bundle has none for the key
	 * @param key
	 *            the key of the resource
	 * @param parameters
	 *            the parameters for the placeholders of the value
	 */
	public ResourceBundleKey(final String defaultValue, @NonNull final String key,
		final Object[] parameters)
	{
		this.defaultValue = defaultValue;
		this.key = key;
		this.parameters = parameters;
	}

	/**
	 * Creates a new builder without any values
	 *
	 * @return the new builder
	 */
	public static ResourceBundleKey.ResourceBundleKeyBuilder builder()
	{
		return new ResourceBundleKey.ResourceBundleKeyBuilder();
	}

	/**
	 * Creates a new builder that starts with the values of this object
	 *
	 * @return the new builder
	 */
	public ResourceBundleKey.ResourceBundleKeyBuilder toBuilder()
	{
		return new ResourceBundleKey.ResourceBundleKeyBuilder().defaultValue(this.defaultValue)
			.key(this.key).parameters(this.parameters);
	}

	/**
	 * Gets the value to take when the resource bundle has none for the key
	 *
	 * @return the value to take when the resource bundle has none for the key
	 */
	public String getDefaultValue()
	{
		return this.defaultValue;
	}

	/**
	 * Gets the key of the resource
	 *
	 * @return the key of the resource
	 */
	@NonNull
	public String getKey()
	{
		return this.key;
	}

	/**
	 * Gets the parameters for the placeholders of the value
	 *
	 * @return the parameters for the placeholders of the value
	 */
	public Object[] getParameters()
	{
		return this.parameters;
	}

	/**
	 * Sets the value to take when the resource bundle has none for the key
	 *
	 * @param defaultValue
	 *            the value to take when the resource bundle has none for the key
	 */
	public void setDefaultValue(final String defaultValue)
	{
		this.defaultValue = defaultValue;
	}

	/**
	 * Sets the key of the resource
	 *
	 * @param key
	 *            the key of the resource
	 */
	public void setKey(@NonNull final String key)
	{
		this.key = key;
	}

	/**
	 * Sets the parameters for the placeholders of the value
	 *
	 * @param parameters
	 *            the parameters for the placeholders of the value
	 */
	public void setParameters(final Object[] parameters)
	{
		this.parameters = parameters;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public boolean equals(final Object o)
	{
		if (o == this)
			return true;
		if (!(o instanceof ResourceBundleKey))
			return false;
		final ResourceBundleKey other = (ResourceBundleKey)o;
		if (!other.canEqual(this))
			return false;
		if (!Objects.equals(this.getDefaultValue(), other.getDefaultValue()))
			return false;
		if (!Objects.equals(this.getKey(), other.getKey()))
			return false;
		if (!Arrays.deepEquals(this.getParameters(), other.getParameters()))
			return false;
		return true;
	}

	/**
	 * Tells whether the given object may be equal to this one: a subclass that adds state overrides
	 * it, so that {@link #equals(Object)} stays symmetric
	 *
	 * @param other
	 *            the object to compare with
	 * @return true if the given object is a {@link ResourceBundleKey}
	 */
	protected boolean canEqual(final Object other)
	{
		return other instanceof ResourceBundleKey;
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
			+ (this.getDefaultValue() == null ? 43 : this.getDefaultValue().hashCode());
		hash = hash * prime + (this.getKey() == null ? 43 : this.getKey().hashCode());
		hash = hash * prime + Arrays.deepHashCode(this.getParameters());
		return hash;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String toString()
	{
		return "ResourceBundleKey(defaultValue=" + this.getDefaultValue() + ", key=" + this.getKey()
			+ ", parameters=" + Arrays.deepToString(this.getParameters()) + ")";
	}

	/**
	 * The builder of a {@link ResourceBundleKey}
	 */
	public static class ResourceBundleKeyBuilder
	{

		/** The value to take when the resource bundle has none for the key. */
		private String defaultValue;

		/** The key of the resource. */
		private String key;

		/** The parameters for the placeholders of the value. */
		private Object[] parameters;

		ResourceBundleKeyBuilder()
		{
		}

		/**
		 * Sets the value to take when the resource bundle has none for the key
		 *
		 * @param defaultValue
		 *            the value to take when the resource bundle has none for the key
		 * @return {@code this}
		 */
		public ResourceBundleKey.ResourceBundleKeyBuilder defaultValue(final String defaultValue)
		{
			this.defaultValue = defaultValue;
			return this;
		}

		/**
		 * Sets the key of the resource
		 *
		 * @param key
		 *            the key of the resource
		 * @return {@code this}
		 */
		public ResourceBundleKey.ResourceBundleKeyBuilder key(@NonNull final String key)
		{
			this.key = key;
			return this;
		}

		/**
		 * Sets the parameters for the placeholders of the value
		 *
		 * @param parameters
		 *            the parameters for the placeholders of the value
		 * @return {@code this}
		 */
		public ResourceBundleKey.ResourceBundleKeyBuilder parameters(final Object[] parameters)
		{
			this.parameters = parameters;
			return this;
		}

		/**
		 * Builds a new {@link ResourceBundleKey} with the values given to this builder
		 *
		 * @return the new {@link ResourceBundleKey}
		 */
		public ResourceBundleKey build()
		{
			return new ResourceBundleKey(this.defaultValue, this.key, this.parameters);
		}

		/**
		 * {@inheritDoc}
		 */
		@Override
		public String toString()
		{
			return "ResourceBundleKey.ResourceBundleKeyBuilder(defaultValue=" + this.defaultValue
				+ ", key=" + this.key + ", parameters=" + Arrays.deepToString(this.parameters)
				+ ")";
		}
	}
}
