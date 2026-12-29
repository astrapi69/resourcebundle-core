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
package io.github.astrapi69.resourcebundle;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertNotSame;
import static org.testng.Assert.assertTrue;
import static org.testng.Assert.expectThrows;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.function.Function;
import java.util.function.UnaryOperator;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.astrapi69.resourcebundle.inspector.core.KeyValueLists;
import io.github.astrapi69.resourcebundle.inspector.search.processor.KeySearchBean;
import io.github.astrapi69.resourcebundle.inspector.search.processor.UnusedKeysSearchResult;
import io.github.astrapi69.resourcebundle.inspector.search.processor.UsedKeysSearchResult;
import io.github.astrapi69.resourcebundle.locale.BundleKey;
import io.github.astrapi69.resourcebundle.locale.ResourceBundleKey;

/**
 * The unit test class for what the model classes have in common: when two objects are equal, what
 * their text names, and that every way to make one gives the same object
 */
public class ModelClassesTest
{

	/**
	 * One model class
	 *
	 * @param name
	 *            the name of the class
	 * @param made
	 *            the ways to make an object from the values of all fields
	 * @param copied
	 *            makes a copy of an object through its builder, or null if the class has no builder
	 * @param values
	 *            gives for each field and a number a value, a new object with each call
	 * @param text
	 *            the text of an object with the values
	 */
	private record Model(String name, List<Function<Object[], Object>> made,
		UnaryOperator<Object> copied, List<Function<Integer, Object>> values, String text) {

		private Object[] fields()
		{
			return values.stream().map(value -> value.apply(1)).toArray();
		}

		private Object with(final int field, final Object value)
		{
			final Object[] fields = fields();
			fields[field] = value;
			return made.get(0).apply(fields);
		}

		private Object object()
		{
			return made.get(0).apply(fields());
		}

		@Override
		public String toString()
		{
			return name;
		}
	}

	private static Properties properties(final int number)
	{
		final Properties properties = new Properties();
		properties.setProperty("key" + number, "value" + number);
		return properties;
	}

	private static Model resourceBundleKey()
	{
		return new Model("ResourceBundleKey",
			List.of(
				fields -> new ResourceBundleKey((String)fields[0], (String)fields[1],
					(Object[])fields[2]),
				fields -> ResourceBundleKey.builder().defaultValue((String)fields[0])
					.key((String)fields[1]).parameters((Object[])fields[2]).build(),
				fields -> {
					final ResourceBundleKey key = new ResourceBundleKey();
					key.setDefaultValue((String)fields[0]);
					key.setKey((String)fields[1]);
					key.setParameters((Object[])fields[2]);
					return key;
				}),
			key -> ((ResourceBundleKey)key).toBuilder().build(),
			List.of(number -> "default" + number, number -> "key" + number,
				number -> new Object[] { "parameter" + number, new int[] { number } }),
			"ResourceBundleKey(defaultValue=default1, key=key1, parameters=[parameter1, [1]])");
	}

	private static Model bundleKey()
	{
		return new Model("BundleKey",
			List.of(
				fields -> new BundleKey((String)fields[0], (Locale)fields[1],
					(ResourceBundleKey)fields[2]),
				fields -> BundleKey.builder().baseName((String)fields[0]).locale((Locale)fields[1])
					.resourceBundleKey((ResourceBundleKey)fields[2]).build(),
				fields -> {
					final BundleKey key = new BundleKey();
					key.setBaseName((String)fields[0]);
					key.setLocale((Locale)fields[1]);
					key.setResourceBundleKey((ResourceBundleKey)fields[2]);
					return key;
				}),
			key -> ((BundleKey)key).toBuilder().build(),
			List.of(number -> "base" + number, number -> Locale.of("l" + (char)('a' + number)),
				number -> ResourceBundleKey.builder().key("key" + number).build()),
			"BundleKey(baseName=base1, locale=lb, resourceBundleKey="
				+ "ResourceBundleKey(defaultValue=null, key=key1, parameters=null))");
	}

	@SuppressWarnings("unchecked")
	private static Model keySearchBean()
	{
		return new Model("KeySearchBean",
			List.of(
				fields -> new KeySearchBean((Properties)fields[0], (Set<File>)fields[1],
					(String[])fields[2], (Locale)fields[3], (File)fields[4]),
				fields -> KeySearchBean.builder().base((Properties)fields[0])
					.exclude((Set<File>)fields[1]).fileExtensions((String[])fields[2])
					.locale((Locale)fields[3]).searchDir((File)fields[4]).build(),
				fields -> KeySearchBean.newKeySearchBean((Properties)fields[0], (File)fields[4],
					(Set<File>)fields[1], (Locale)fields[3], (String[])fields[2]),
				fields -> {
					final KeySearchBean bean = new KeySearchBean();
					bean.setBase((Properties)fields[0]);
					bean.setExclude((Set<File>)fields[1]);
					bean.setFileExtensions((String[])fields[2]);
					bean.setLocale((Locale)fields[3]);
					bean.setSearchDir((File)fields[4]);
					return bean;
				}),
			bean -> ((KeySearchBean)bean).toBuilder().build(),
			List.of(ModelClassesTest::properties, number -> Set.of(new File("exclude" + number)),
				number -> new String[] { "extension" + number },
				number -> Locale.of("l" + (char)('a' + number)),
				number -> new File("directory" + number)),
			"KeySearchBean(base={key1=value1}, exclude=[exclude1], fileExtensions=[extension1], "
				+ "locale=lb, searchDir=directory1)");
	}

	@SuppressWarnings("unchecked")
	private static Model unusedKeysSearchResult()
	{
		return new Model("UnusedKeysSearchResult", List.of(
			fields -> new UnusedKeysSearchResult((Set<String>)fields[0]),
			fields -> UnusedKeysSearchResult.builder().unusedKeys((Set<String>)fields[0]).build(),
			fields -> {
				final UnusedKeysSearchResult found = new UnusedKeysSearchResult();
				found.setUnusedKeys((Set<String>)fields[0]);
				return found;
			}), found -> ((UnusedKeysSearchResult)found).toBuilder().build(),
			List.of(number -> Set.of("key" + number)), "UnusedKeysSearchResult(unusedKeys=[key1])");
	}

	private static Model usedKeysSearchResult()
	{
		return new Model("UsedKeysSearchResult",
			List.of(
				fields -> new UsedKeysSearchResult((KeySearchBean)fields[0], (Properties)fields[1]),
				fields -> UsedKeysSearchResult.builder().searchModel((KeySearchBean)fields[0])
					.used((Properties)fields[1]).build(),
				fields -> {
					final UsedKeysSearchResult found = new UsedKeysSearchResult();
					found.setSearchModel((KeySearchBean)fields[0]);
					found.setUsed((Properties)fields[1]);
					return found;
				}),
			found -> ((UsedKeysSearchResult)found).toBuilder().build(),
			List.of(
				number -> KeySearchBean.builder().searchDir(new File("directory" + number)).build(),
				ModelClassesTest::properties),
			"UsedKeysSearchResult(searchModel=KeySearchBean(base=null, exclude=[], "
				+ "fileExtensions=null, locale=null, searchDir=directory1), used={key1=value1})");
	}

	@SuppressWarnings("unchecked")
	private static Model keyValueLists()
	{
		return new Model("KeyValueLists", List.of(fields -> {
			final KeyValueLists lists = new KeyValueLists();
			lists.getDuplicateMap().putAll((Map<String, Integer>)fields[0]);
			lists.getDuplicateValueMap().putAll((Map<String, List<String>>)fields[1]);
			lists.getKeys().addAll((List<String>)fields[2]);
			lists.getValues().addAll((List<String>)fields[3]);
			return lists;
		}), null,
			List.of(number -> Map.of("key", number),
				number -> Map.of("key", List.of("value" + number)), number -> List.of("k" + number),
				number -> List.of("v" + number)),
			"KeyValueLists(duplicateMap={key=1}, duplicateValueMap={key=[value1]}, keys=[k1], "
				+ "values=[v1])");
	}

	/**
	 * Gives every model class
	 *
	 * @return the cases
	 */
	@DataProvider
	public Object[][] models()
	{
		return new Object[][] { { resourceBundleKey() }, { bundleKey() }, { keySearchBean() },
				{ unusedKeysSearchResult() }, { usedKeysSearchResult() }, { keyValueLists() } };
	}

	/**
	 * Gives every field of every model class whose value can be null, but for the one that refuses
	 * it
	 *
	 * @return the cases, the model class and the number of the field
	 */
	@DataProvider
	public Object[][] fieldsThatMayBeNull()
	{
		final List<Object[]> cases = new ArrayList<>();
		for (final Model model : List.of(resourceBundleKey(), bundleKey(), keySearchBean(),
			unusedKeysSearchResult(), usedKeysSearchResult()))
		{
			for (int field = 0; field < model.values().size(); field++)
			{
				if (!(model.name().equals("ResourceBundleKey") && field == 1))
				{
					cases.add(new Object[] { model, field });
				}
			}
		}
		return cases.toArray(Object[][]::new);
	}

	/**
	 * Two objects with the same content are equal and have the same hash code, whichever way they
	 * were made; arrays count by their content
	 *
	 * @param model
	 *            the model class
	 */
	@Test(dataProvider = "models")
	public void sameContentIsEqualWhicheverWayTheObjectWasMade(final Model model)
	{
		final Object expected = model.object();

		assertEquals(expected, expected);
		for (final Function<Object[], Object> way : model.made())
		{
			final Object actual = way.apply(model.fields());
			assertNotSame(actual, expected);
			assertEquals(actual, expected);
			assertEquals(actual.hashCode(), expected.hashCode());
		}
	}

	/**
	 * Gives every model class that has a builder
	 *
	 * @return the cases
	 */
	@DataProvider
	public Object[][] modelsWithABuilder()
	{
		return Arrays.stream(models()).filter(model -> ((Model)model[0]).copied() != null)
			.toArray(Object[][]::new);
	}

	/**
	 * A copy through the builder is a new object with the same content
	 *
	 * @param model
	 *            the model class
	 */
	@Test(dataProvider = "modelsWithABuilder")
	public void aCopyThroughTheBuilderHasTheSameContent(final Model model)
	{
		final Object expected = model.object();

		final Object actual = model.copied().apply(expected);

		assertNotSame(actual, expected);
		assertEquals(actual, expected);
	}

	/**
	 * A different value in one field alone is enough to tell two objects apart, in both directions
	 *
	 * @param model
	 *            the model class
	 */
	@Test(dataProvider = "models")
	public void everyFieldAloneTellsTwoObjectsApart(final Model model)
	{
		for (int field = 0; field < model.values().size(); field++)
		{
			final Object other = model.with(field, model.values().get(field).apply(2));

			assertFalse(model.object().equals(other), "field " + field);
			assertFalse(other.equals(model.object()), "field " + field);
		}
	}

	/**
	 * A null in a field is a content like any other: equal to a null, different from a value
	 *
	 * @param model
	 *            the model class
	 * @param field
	 *            the number of the field
	 */
	@Test(dataProvider = "fieldsThatMayBeNull")
	public void aNullIsEqualToANullAndDifferentFromAValue(final Model model, final int field)
	{
		final Object withNull = model.with(field, null);

		assertFalse(withNull.equals(model.object()));
		assertFalse(model.object().equals(withNull));
		assertEquals(withNull, model.with(field, null));
		assertEquals(withNull.hashCode(), model.with(field, null).hashCode());
	}

	/**
	 * No object is equal to null or to an object of another class
	 *
	 * @param model
	 *            the model class
	 */
	@Test(dataProvider = "models")
	public void nothingOfAnotherClassIsEqual(final Model model)
	{
		assertFalse(model.object().equals(null));
		assertFalse(model.object().equals(model.text()));
		for (final Object[] other : models())
		{
			if (!((Model)other[0]).name().equals(model.name()))
			{
				assertNotEquals(model.object(), ((Model)other[0]).object());
			}
		}
	}

	/**
	 * A subclass that adds content of its own can refuse to be equal to its parent, and then the
	 * parent refuses as well
	 */
	@Test
	public void aSubclassThatRefusesItsParentIsRefusedByIt()
	{
		final UnusedKeysSearchResult parent = new UnusedKeysSearchResult(Set.of("key"));
		final UnusedKeysSearchResult refusing = new UnusedKeysSearchResult(Set.of("key"))
		{
			@Override
			protected boolean canEqual(final Object other)
			{
				return other != null && other.getClass() == getClass();
			}
		};
		final UnusedKeysSearchResult plain = new UnusedKeysSearchResult(Set.of("key"))
		{
		};

		assertFalse(parent.equals(refusing));
		assertTrue(parent.equals(plain));
		assertTrue(plain.equals(parent));
	}

	/**
	 * The text names every field with its value, an array with its content
	 *
	 * @param model
	 *            the model class
	 */
	@Test(dataProvider = "models")
	public void theTextNamesEveryField(final Model model)
	{
		assertEquals(model.object().toString(), model.text());
	}

	/**
	 * The text of a builder names what it was given so far
	 */
	@Test
	public void theTextOfABuilderNamesWhatItWasGiven()
	{
		assertEquals(
			ResourceBundleKey.builder().key("key").parameters(new Object[] { 1 }).toString(),
			"ResourceBundleKey.ResourceBundleKeyBuilder(defaultValue=null, key=key, "
				+ "parameters=[1])");
		assertEquals(BundleKey.builder().baseName("base").toString(),
			"BundleKey.BundleKeyBuilder(baseName=base, locale=null, resourceBundleKey=null)");
		assertTrue(KeySearchBean.builder().searchDir(new File("directory")).toString()
			.endsWith("fileExtensions=null, locale=null, searchDir=directory)"));
		assertTrue(UnusedKeysSearchResult.builder().unusedKeys(Set.of("key")).toString()
			.endsWith("=[key])"));
		assertTrue(UsedKeysSearchResult.builder().used(properties(1)).toString()
			.endsWith("={key1=value1})"));
	}

	/**
	 * The key of a resource bundle is never null: the constructor, the setter and the builder
	 * refuse it and name the field
	 */
	@Test
	public void aResourceBundleKeyRefusesANullAsItsKey()
	{
		final ResourceBundleKey key = new ResourceBundleKey();
		final String expected = "key is marked non-null but is null";

		assertEquals(expectThrows(NullPointerException.class,
			() -> new ResourceBundleKey("default", null, null)).getMessage(), expected);
		assertEquals(expectThrows(NullPointerException.class, () -> key.setKey(null)).getMessage(),
			expected);
		assertEquals(
			expectThrows(NullPointerException.class, () -> ResourceBundleKey.builder().key(null))
				.getMessage(),
			expected);
	}
}
