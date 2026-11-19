package de.umr.event.schema;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.locationtech.jts.geom.Geometry;

/**
 * An attribute represents a single element of a schema. It consists of a name
 * (unique within a schema) and a type.
 */
public final class Attribute {

    /**
     * data types
     */
    public enum DataType {
    	/**
         * Corresponding to java.lang.Boolean
         */
        BOOLEAN(Boolean.class, false, false, false),
        /**
         * Corresponding to java.lang.Byte
         */
        BYTE(Byte.class, true, true, false),
        /**
         * Corresponding to java.lang.Short
         */
        SHORT(Short.class, true, true, false),
        /**
         * Corresponding to java.lang.Integer
         */
        INTEGER(Integer.class, true, true, false),
        /**
         * Corresponding to java.lang.Long
         */
        LONG(Long.class, true, true, false),
        /**
         * Corresponding to java.lang.Float
         */
        FLOAT(Float.class, true, false, true),
        /**
         * Corresponding to java.lang.Double
         */
        DOUBLE(Double.class, true, false, true),
        /**
         * Corresponding to java.lang.String
         */
        STRING(String.class, false, false, false),
        /**
         * Corresponding to java.com.vividsolution.jts.geom.Geometry
         */
        GEOMETRY(Geometry.class, false, false, false);

		private final Class<?>	javaType;
		private final boolean	numeric;
		private final boolean	integral;
		private final boolean	decimal;

		private DataType(Class<?> javaType, boolean numeric, boolean integral, boolean decimal) {
			this.javaType = javaType;
			this.numeric = numeric;
			this.integral = integral;
			this.decimal = decimal;
		}

		public Class<?> getJavaType() {
			return javaType;
		}

		public boolean isNumeric() {
			return numeric;
		}

		public boolean isIntegral() {
			return integral;
		}

		public boolean isDecimal() {
			return decimal;
		}

		public static DataType getGCT(DataType t1, DataType t2) {
			if ( t1 == t2 )
				return t1;
			else if ( !(t1.isNumeric() && t2.isNumeric()) )
				throw new IncompatibleTypeException("No common type for " + t1 + " and " + t2 + ".");

			return values()[Math.max(t1.ordinal(), t2.ordinal())];
		}

		public static DataType fromValue(Object value) {
			return fromClass(value.getClass());
		}

		public static DataType fromClass(Class<?> clazz) {
			for (DataType t : values())
				if ( t.javaType.isAssignableFrom(clazz) )
					return t;
			throw new IllegalArgumentException("No datatype for class: " + clazz.getName());
		}
	}
	
	public static enum SchemaProperty {
		QUALIFIER("q_id"),
		NULLABLE("nullable");
		
		public final String key;
		
		private SchemaProperty(String key) {
			this.key = key;
		}
	}

	/**
	 * The name of the attribute that has to be unique within a schema.
	 */
	private String				name;

	/**
	 * The JEPC data type of the attribute.
	 */
	private DataType			type;

	/**
	 * Custom attribute properties.
	 */
	private Map<String, String>	properties;

	/**
	 * Creates a new attribute.
	 * 
	 * @param name
	 *            the name of the attribute
	 * @param type
	 *            the JEPC data type of the attribute
	 */
	public Attribute(String name, DataType type) {
		//TODO: This case-insensitive thing is not consistent.
		if ( !name.matches("[a-zA-Z]+[a-zA-Z0-9_]*") )
			throw new SchemaException("Illegal attribute name: " + name + ". Must be of the form [a-zA-Z][a-zA-Z0-9_]*");
		
		this.name = name.toUpperCase();
		this.type = type;
		this.properties = new HashMap<>();
	}

	public Attribute(Attribute a) {
		this.name = a.name;
		this.type = a.type;
		this.properties = new HashMap<>(a.properties);
	}

	/**
	 * @return this attribute's name
	 */
	public String getName() {
		return name;
	}
	
	public String getQualifiedName() {
		String qualifier = properties.get(SchemaProperty.QUALIFIER.key);
		return qualifier != null ? qualifier + "." + name : name;
	}
	
	public void setQualifier(String name) {
		properties.put(SchemaProperty.QUALIFIER.key, name == null ? null : name.toUpperCase());
	}
	
	public String getQualifier() {
		return properties.get(SchemaProperty.QUALIFIER.key);
	}

	public void setName(String name) {
		if ( !name.matches("[a-zA-Z]+[a-zA-Z0-9_]*") )
			throw new SchemaException("Illegal attribute name: " + name + ". Must be of the form [a-zA-Z][a-zA-Z0-9_]*");
		this.name = name.toUpperCase();
	}

	public Set<String> getProperties() {
		return properties.keySet();
	}

	/**
	 * @return this attribute's type
	 */
	public DataType getType() {
		return type;
	}

	public void setType(DataType type) {
		this.type = type;
	}

	/**
	 * @{inheritDoc}
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((this.type == null) ? 0 : this.type.hashCode());
		result = prime * result + ((this.name == null) ? 0 : this.name.hashCode());
		result = prime * result + ((this.properties == null) ? 0 : this.properties.hashCode());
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
		Attribute other = (Attribute) obj;
		if ( this.type != other.type )
			return false;
		if ( this.name == null ) {
			if ( other.name != null )
				return false;
		}
		else if ( !this.name.equals(other.name) )
			return false;
		if ( this.properties == null ) {
			if ( other.properties != null )
				return false;
		}
		else if ( !this.properties.equals(other.properties) )
			return false;
		return true;
	}

	@Override
	public String toString() {
		return getQualifiedName() + ":" + type;
	}

	public Attribute copy() {
		return new Attribute(this);
	}

	public void setNullable( boolean value ) {
		setProperty(SchemaProperty.NULLABLE.key, Boolean.toString(value));
	}
	
	public boolean isNullable() {
		return Boolean.valueOf(getProperty(SchemaProperty.NULLABLE.key));
	}

	public String getProperty(String property) {
		return properties.get(property);
	}

	public Attribute setProperty(String property, String value) {
		properties.put(property, value);
		return this;
	}

	public Attribute removeProperty(String property) {
		if ( hasProperty(property) )
			properties.remove(property);
		return this;
	}

	public boolean hasProperty(String property) {
		return properties.containsKey(property);
	}
}
