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

import java.io.File;
import java.util.Arrays;
import java.util.Locale;
import java.util.Objects;
import java.util.Properties;
import java.util.Set;

import io.github.astrapi69.collection.set.SetFactory;

/**
 * The class {@link KeySearchBean} is model bean for search keys in all kind of files. For instance
 * in java files.
 *
 * Written out from what Lombok's {@code @Getter}, {@code @Setter}, {@code @EqualsAndHashCode},
 * {@code @ToString}, {@code @NoArgsConstructor}, {@code @AllArgsConstructor} and
 * {@code @Builder(toBuilder = true)} generated, so that every generated member carries its Javadoc;
 * the members, their signatures and the texts of {@link #toString()} are the ones Lombok generated
 */
public class KeySearchBean
{
	/** The properties that contain the keys to search for. */
	private Properties base;

	/** The files to leave out of the search. */
	private Set<File> exclude;

	/** The extensions of the files to search. */
	private String[] fileExtensions;

	/** The locale of the properties. */
	private Locale locale;

	/** The directory the search begins in. */
	private File searchDir;

	/**
	 * Instantiates a new {@link KeySearchBean} with an empty collection as {@code exclude}
	 */
	public KeySearchBean()
	{
		this.exclude = SetFactory.newHashSet();
	}

	/**
	 * Instantiates a new {@link KeySearchBean} with the given values
	 *
	 * @param base
	 *            the properties that contain the keys to search for
	 * @param exclude
	 *            the files to leave out of the search
	 * @param fileExtensions
	 *            the extensions of the files to search
	 * @param locale
	 *            the locale of the properties
	 * @param searchDir
	 *            the directory the search begins in
	 */
	public KeySearchBean(final Properties base, final Set<File> exclude,
		final String[] fileExtensions, final Locale locale, final File searchDir)
	{
		this.base = base;
		this.exclude = exclude;
		this.fileExtensions = fileExtensions;
		this.locale = locale;
		this.searchDir = searchDir;
	}

	/**
	 * Factory method to create a new {@link KeySearchBean} with the given arguments
	 *
	 * @param properties
	 *            the properties that contain the keys to search
	 * @param searchDir
	 *            the directory where the search shell be begin
	 * @param exclude
	 *            The files to be excluded
	 * @param locale
	 *            the locale from the properties
	 * @param fileExtensions
	 *            the file extensions to find
	 * @return the new {@link KeySearchBean}
	 */
	public static KeySearchBean newKeySearchBean(final Properties properties, final File searchDir,
		final Set<File> exclude, final Locale locale, final String... fileExtensions)
	{
		return KeySearchBean.builder().base(properties).searchDir(searchDir).exclude(exclude)
			.locale(locale).fileExtensions(fileExtensions).build();
	}

	/**
	 * Creates a new builder without any values
	 *
	 * @return the new builder
	 */
	public static KeySearchBean.KeySearchBeanBuilder builder()
	{
		return new KeySearchBean.KeySearchBeanBuilder();
	}

	/**
	 * Creates a new builder that starts with the values of this object
	 *
	 * @return the new builder
	 */
	public KeySearchBean.KeySearchBeanBuilder toBuilder()
	{
		return new KeySearchBean.KeySearchBeanBuilder().base(this.base).exclude(this.exclude)
			.fileExtensions(this.fileExtensions).locale(this.locale).searchDir(this.searchDir);
	}

	/**
	 * Gets the properties that contain the keys to search for
	 *
	 * @return the properties that contain the keys to search for
	 */
	public Properties getBase()
	{
		return this.base;
	}

	/**
	 * Gets the files to leave out of the search
	 *
	 * @return the files to leave out of the search
	 */
	public Set<File> getExclude()
	{
		return this.exclude;
	}

	/**
	 * Gets the extensions of the files to search
	 *
	 * @return the extensions of the files to search
	 */
	public String[] getFileExtensions()
	{
		return this.fileExtensions;
	}

	/**
	 * Gets the locale of the properties
	 *
	 * @return the locale of the properties
	 */
	public Locale getLocale()
	{
		return this.locale;
	}

	/**
	 * Gets the directory the search begins in
	 *
	 * @return the directory the search begins in
	 */
	public File getSearchDir()
	{
		return this.searchDir;
	}

	/**
	 * Sets the properties that contain the keys to search for
	 *
	 * @param base
	 *            the properties that contain the keys to search for
	 */
	public void setBase(final Properties base)
	{
		this.base = base;
	}

	/**
	 * Sets the files to leave out of the search
	 *
	 * @param exclude
	 *            the files to leave out of the search
	 */
	public void setExclude(final Set<File> exclude)
	{
		this.exclude = exclude;
	}

	/**
	 * Sets the extensions of the files to search
	 *
	 * @param fileExtensions
	 *            the extensions of the files to search
	 */
	public void setFileExtensions(final String[] fileExtensions)
	{
		this.fileExtensions = fileExtensions;
	}

	/**
	 * Sets the locale of the properties
	 *
	 * @param locale
	 *            the locale of the properties
	 */
	public void setLocale(final Locale locale)
	{
		this.locale = locale;
	}

	/**
	 * Sets the directory the search begins in
	 *
	 * @param searchDir
	 *            the directory the search begins in
	 */
	public void setSearchDir(final File searchDir)
	{
		this.searchDir = searchDir;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public boolean equals(final Object o)
	{
		if (o == this)
			return true;
		if (!(o instanceof KeySearchBean))
			return false;
		final KeySearchBean other = (KeySearchBean)o;
		if (!other.canEqual(this))
			return false;
		if (!Objects.equals(this.getBase(), other.getBase()))
			return false;
		if (!Objects.equals(this.getExclude(), other.getExclude()))
			return false;
		if (!Arrays.deepEquals(this.getFileExtensions(), other.getFileExtensions()))
			return false;
		if (!Objects.equals(this.getLocale(), other.getLocale()))
			return false;
		if (!Objects.equals(this.getSearchDir(), other.getSearchDir()))
			return false;
		return true;
	}

	/**
	 * Tells whether the given object may be equal to this one: a subclass that adds state overrides
	 * it, so that {@link #equals(Object)} stays symmetric
	 *
	 * @param other
	 *            the object to compare with
	 * @return true if the given object is a {@link KeySearchBean}
	 */
	protected boolean canEqual(final Object other)
	{
		return other instanceof KeySearchBean;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public int hashCode()
	{
		final int prime = 59;
		int hash = 1;
		hash = hash * prime + (this.getBase() == null ? 43 : this.getBase().hashCode());
		hash = hash * prime + (this.getExclude() == null ? 43 : this.getExclude().hashCode());
		hash = hash * prime + Arrays.deepHashCode(this.getFileExtensions());
		hash = hash * prime + (this.getLocale() == null ? 43 : this.getLocale().hashCode());
		hash = hash * prime + (this.getSearchDir() == null ? 43 : this.getSearchDir().hashCode());
		return hash;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String toString()
	{
		return "KeySearchBean(base=" + this.getBase() + ", exclude=" + this.getExclude()
			+ ", fileExtensions=" + Arrays.deepToString(this.getFileExtensions()) + ", locale="
			+ this.getLocale() + ", searchDir=" + this.getSearchDir() + ")";
	}

	/**
	 * The builder of a {@link KeySearchBean}
	 */
	public static class KeySearchBeanBuilder
	{

		/** The properties that contain the keys to search for. */
		private Properties base;

		/** The files to leave out of the search. */
		private Set<File> exclude;

		/** The flag if {@code exclude} was given; if not, every build gets a new one. */
		private boolean excludeGiven;

		/** The extensions of the files to search. */
		private String[] fileExtensions;

		/** The locale of the properties. */
		private Locale locale;

		/** The directory the search begins in. */
		private File searchDir;

		KeySearchBeanBuilder()
		{
		}

		/**
		 * Sets the properties that contain the keys to search for
		 *
		 * @param base
		 *            the properties that contain the keys to search for
		 * @return {@code this}
		 */
		public KeySearchBean.KeySearchBeanBuilder base(final Properties base)
		{
			this.base = base;
			return this;
		}

		/**
		 * Sets the files to leave out of the search
		 *
		 * @param exclude
		 *            the files to leave out of the search
		 * @return {@code this}
		 */
		public KeySearchBean.KeySearchBeanBuilder exclude(final Set<File> exclude)
		{
			this.exclude = exclude;
			this.excludeGiven = true;
			return this;
		}

		/**
		 * Sets the extensions of the files to search
		 *
		 * @param fileExtensions
		 *            the extensions of the files to search
		 * @return {@code this}
		 */
		public KeySearchBean.KeySearchBeanBuilder fileExtensions(final String[] fileExtensions)
		{
			this.fileExtensions = fileExtensions;
			return this;
		}

		/**
		 * Sets the locale of the properties
		 *
		 * @param locale
		 *            the locale of the properties
		 * @return {@code this}
		 */
		public KeySearchBean.KeySearchBeanBuilder locale(final Locale locale)
		{
			this.locale = locale;
			return this;
		}

		/**
		 * Sets the directory the search begins in
		 *
		 * @param searchDir
		 *            the directory the search begins in
		 * @return {@code this}
		 */
		public KeySearchBean.KeySearchBeanBuilder searchDir(final File searchDir)
		{
			this.searchDir = searchDir;
			return this;
		}

		/**
		 * Builds a new {@link KeySearchBean} with the values given to this builder
		 *
		 * @return the new {@link KeySearchBean}
		 */
		public KeySearchBean build()
		{
			return new KeySearchBean(this.base,
				this.excludeGiven ? this.exclude : SetFactory.newHashSet(), this.fileExtensions,
				this.locale, this.searchDir);
		}

		/**
		 * {@inheritDoc}
		 */
		@Override
		public String toString()
		{
			return "KeySearchBean.KeySearchBeanBuilder(base=" + this.base + ", exclude$value="
				+ this.exclude + ", fileExtensions=" + Arrays.deepToString(this.fileExtensions)
				+ ", locale=" + this.locale + ", searchDir=" + this.searchDir + ")";
		}
	}
}
