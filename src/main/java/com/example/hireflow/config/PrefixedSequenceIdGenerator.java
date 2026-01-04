package com.example.hireflow.config;

import org.hibernate.HibernateException;
import org.hibernate.MappingException;
import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.enhanced.SequenceStyleGenerator;
import org.hibernate.service.ServiceRegistry;
import org.hibernate.type.Type;
import org.hibernate.type.spi.TypeConfiguration;

import java.io.Serializable;
import java.util.Objects;
import java.util.Properties;

/**
 * Generates String IDs like: PREFIX-000001
 * Backed by a database sequence (SequenceStyleGenerator).
 *
 * Params:
 * - sequence_name (hibernate standard)
 * - increment_size (hibernate standard)
 * - prefix (custom)
 * - numberFormat (custom, default %06d)
 */
public class PrefixedSequenceIdGenerator extends SequenceStyleGenerator {

    public static final String PREFIX_PARAM = "prefix";
    public static final String NUMBER_FORMAT_PARAM = "numberFormat";

    private String prefix;
    private String numberFormat;

    @Override
    @SuppressWarnings({"deprecation", "removal"})
    public void configure(Type type, Properties params, ServiceRegistry serviceRegistry) throws MappingException {
    // Ensure Hibernate uses a numeric sequence internally
        Type longType = new TypeConfiguration()
                .getBasicTypeRegistry()
                .getRegisteredType(Long.class);

        super.configure(longType, params, serviceRegistry);

        String configuredPrefix = params.getProperty(PREFIX_PARAM, "");
        this.prefix = configuredPrefix == null ? "" : configuredPrefix.trim();

        String fmt = params.getProperty(NUMBER_FORMAT_PARAM, "%06d");
        this.numberFormat = (fmt == null || fmt.isBlank()) ? "%06d" : fmt.trim();

    // Basic sanity check
        try {
            String.format(this.numberFormat, 1L);
        } catch (Exception e) {
            throw new MappingException("Invalid numberFormat for PrefixedSequenceIdGenerator: " + this.numberFormat, e);
        }
    }

    @Override
    public Serializable generate(SharedSessionContractImplementor session, Object object) throws HibernateException {
        Objects.requireNonNull(session, "session must not be null");
        Object seq = super.generate(session, object);
        long value = ((Number) seq).longValue();

        String effectivePrefix = this.prefix;
        if (effectivePrefix == null || effectivePrefix.isBlank()) {
            String entity = (object == null) ? "ENTITY" : object.getClass().getSimpleName().toUpperCase();
            effectivePrefix = entity + "-";
        }

        return effectivePrefix + String.format(numberFormat, value);
    }
}
