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
package io.github.astrapi69.resourcebundle.inspector.core;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

/**
 * The Class KeyValueLists holds to lists for the keys and values from a properties file and a map
 * to save duplicate keys and the occurrences of it. It is used to find duplicate keys in a
 * properties file.
 *
 * Written out from what Lombok's {@code @Data} generated, so that every generated member carries
 * its Javadoc; the members, their signatures and the texts of {@link #toString()} are the ones
 * Lombok generated
 */
public class KeyValueLists implements Serializable
{

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** The duplicate keys, each with the number of its further occurrences. */
	private final Map<String, Integer> duplicateMap = new TreeMap<>();

	/** The duplicate keys, each with the values of its further occurrences. */
	private final Map<String, List<String>> duplicateValueMap = new LinkedHashMap<>();

	/** The keys of the properties file. */
	private final List<String> keys = new ArrayList<>();

	/** The values of the properties file. */
	private final List<String> values = new ArrayList<>();

	/**
	 * Instantiates a new {@link KeyValueLists} with empty lists and maps
	 */
	public KeyValueLists()
	{
	}

	/**
	 * Gets the duplicate keys, each with the number of its further occurrences
	 *
	 * @return the duplicate keys, each with the number of its further occurrences
	 */
	public Map<String, Integer> getDuplicateMap()
	{
		return this.duplicateMap;
	}

	/**
	 * Gets the duplicate keys, each with the values of its further occurrences
	 *
	 * @return the duplicate keys, each with the values of its further occurrences
	 */
	public Map<String, List<String>> getDuplicateValueMap()
	{
		return this.duplicateValueMap;
	}

	/**
	 * Gets the keys of the properties file
	 *
	 * @return the keys of the properties file
	 */
	public List<String> getKeys()
	{
		return this.keys;
	}

	/**
	 * Gets the values of the properties file
	 *
	 * @return the values of the properties file
	 */
	public List<String> getValues()
	{
		return this.values;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public boolean equals(final Object o)
	{
		if (o == this)
			return true;
		if (!(o instanceof KeyValueLists))
			return false;
		final KeyValueLists other = (KeyValueLists)o;
		if (!other.canEqual(this))
			return false;
		if (!Objects.equals(this.getDuplicateMap(), other.getDuplicateMap()))
			return false;
		if (!Objects.equals(this.getDuplicateValueMap(), other.getDuplicateValueMap()))
			return false;
		if (!Objects.equals(this.getKeys(), other.getKeys()))
			return false;
		if (!Objects.equals(this.getValues(), other.getValues()))
			return false;
		return true;
	}

	/**
	 * Tells whether the given object may be equal to this one: a subclass that adds state overrides
	 * it, so that {@link #equals(Object)} stays symmetric
	 *
	 * @param other
	 *            the object to compare with
	 * @return true if the given object is a {@link KeyValueLists}
	 */
	protected boolean canEqual(final Object other)
	{
		return other instanceof KeyValueLists;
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
			+ (this.getDuplicateMap() == null ? 43 : this.getDuplicateMap().hashCode());
		hash = hash * prime
			+ (this.getDuplicateValueMap() == null ? 43 : this.getDuplicateValueMap().hashCode());
		hash = hash * prime + (this.getKeys() == null ? 43 : this.getKeys().hashCode());
		hash = hash * prime + (this.getValues() == null ? 43 : this.getValues().hashCode());
		return hash;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String toString()
	{
		return "KeyValueLists(duplicateMap=" + this.getDuplicateMap() + ", duplicateValueMap="
			+ this.getDuplicateValueMap() + ", keys=" + this.getKeys() + ", values="
			+ this.getValues() + ")";
	}
}
