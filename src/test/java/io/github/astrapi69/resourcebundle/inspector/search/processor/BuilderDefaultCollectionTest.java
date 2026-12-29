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

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotSame;
import static org.testng.Assert.assertNull;

import java.util.Collection;
import java.util.Map;
import java.util.function.Supplier;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * The unit test class for the collections that the builders of the search classes give to an object
 * when the caller names none
 */
public class BuilderDefaultCollectionTest
{

	/**
	 * Gives for each builder with such a collection the build without one, on one and the same
	 * builder, and the build with null
	 *
	 * @return the cases, the name of the class first
	 */
	@DataProvider
	public Object[][] builders()
	{
		final KeySearchBean.KeySearchBeanBuilder search = KeySearchBean.builder();
		final UnusedKeysSearchResult.UnusedKeysSearchResultBuilder unused = UnusedKeysSearchResult
			.builder();
		final UsedKeysSearchResult.UsedKeysSearchResultBuilder used = UsedKeysSearchResult
			.builder();
		return new Object[][] {
				{ "KeySearchBean", (Supplier<Object>)() -> search.build().getExclude(),
						(Supplier<Object>)() -> KeySearchBean.builder().exclude(null).build()
							.getExclude() },
				{ "UnusedKeysSearchResult", (Supplier<Object>)() -> unused.build().getUnusedKeys(),
						(Supplier<Object>)() -> UnusedKeysSearchResult.builder().unusedKeys(null)
							.build().getUnusedKeys() },
				{ "UsedKeysSearchResult", (Supplier<Object>)() -> used.build().getUsed(),
						(Supplier<Object>)() -> UsedKeysSearchResult.builder().used(null).build()
							.getUsed() } };
	}

	/**
	 * Every object gets an empty collection of its own, also the second one of the same builder: a
	 * shared one would show in one object what was added to the other
	 *
	 * @param name
	 *            the name of the class
	 * @param withoutCollection
	 *            builds an object without naming a collection and gives the one it has
	 * @param withNull
	 *            not used here
	 */
	@Test(dataProvider = "builders")
	public void twoObjectsOfOneBuilderShareNoCollection(final String name,
		final Supplier<Object> withoutCollection, final Supplier<Object> withNull)
	{
		final Object first = withoutCollection.get();
		final Object second = withoutCollection.get();

		assertEquals(sizeOf(first), 0, name);
		assertEquals(sizeOf(second), 0, name);
		assertNotSame(first, second, name);
	}

	/**
	 * A null that the caller names is kept, it is not replaced by an empty collection
	 *
	 * @param name
	 *            the name of the class
	 * @param withoutCollection
	 *            not used here
	 * @param withNull
	 *            builds an object with null and gives the collection it has
	 */
	@Test(dataProvider = "builders")
	public void aNullTheCallerNamesIsKept(final String name,
		final Supplier<Object> withoutCollection, final Supplier<Object> withNull)
	{
		assertNull(withNull.get(), name);
	}

	private static int sizeOf(final Object collection)
	{
		return collection instanceof Map<?, ?> map
			? map.size()
			: ((Collection<?>)collection).size();
	}
}
