package de.umr.expressions.translation;

import java.util.List;
import java.util.function.Function;

import de.umr.expressions.definition.Expression;

/**
 * Describes an expression.
 */
public class ExpressionDescription<T extends Expression> {
	
	public static enum LanguageIntegration {
		NONE, NATIVE, BY_NAME;
	}
	
	private final LanguageIntegration languageIntegration;
	
	private final List<String> languageNames;
	
	private final int argumentCount;
	
	private final Function<List<Expression>, T> factory;

	/**
	 * Creates a new ExpressionDescription instance
	 * @param languageIntegration
	 * @param languageName
	 * @param argumentCount
	 * @param factory
	 */
	public ExpressionDescription(LanguageIntegration languageIntegration, String languageName, int argumentCount,
			Function<List<Expression>, T> factory) {
		this(languageIntegration,List.of(languageName),argumentCount,factory);
	}
	
	public ExpressionDescription(LanguageIntegration languageIntegration, List<String> languageNames, int argumentCount,
			Function<List<Expression>, T> factory) {
		this.languageIntegration = languageIntegration;
		this.languageNames = languageNames;
		this.argumentCount = argumentCount;
		this.factory = factory;
	}

	
	/**
	 * @return the languageIntegration
	 */
	public LanguageIntegration getLanguageIntegration() {
		return this.languageIntegration;
	}

	
	/**
	 * @return the argumentCount
	 */
	public int getArgumentCount() {
		return this.argumentCount;
	}

	
	/**
	 * @return the factory
	 */
	public Function<List<Expression>, T> getFactory() {
		return this.factory;
	}
	
	/**
	 * @return the languageNames
	 */
	public List<String> getLanguageNames() {
		return this.languageNames;
	}

	/**
	 * @{inheritDoc}
	 */
	@Override
	public String toString() {
		return String.format(
				"%s/%d, integration: %s",
				this.languageNames.size() == 1 ? this.languageNames.get(0) : this.languageNames, this.argumentCount, this.languageIntegration);
	}


	/**
	 * @{inheritDoc}
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + this.argumentCount;
		result = prime * result + ((this.languageNames == null) ? 0 : this.languageNames.hashCode());
		return result;
	}


	/**
	 * @{inheritDoc}
	 */
	@Override
	public boolean equals(Object obj) {
		if ( this == obj )
			return true;
		if ( obj == null )
			return false;
		if ( getClass() != obj.getClass() )
			return false;
		ExpressionDescription<?> other = (ExpressionDescription<?>) obj;
		if ( this.argumentCount != other.argumentCount )
			return false;
		if ( this.languageNames == null ) {
			if ( other.languageNames != null )
				return false;
		}
		else if ( !this.languageNames.equals(other.languageNames) )
			return false;
		return true;
	}
}
