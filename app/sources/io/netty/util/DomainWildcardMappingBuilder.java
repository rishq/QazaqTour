package io.netty.util;

import ch.qos.logback.core.CoreConstants;
import defpackage.coi;
import defpackage.d6e;
import defpackage.k530;
import io.netty.util.internal.ObjectUtil;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public class DomainWildcardMappingBuilder<V> {
    private final V defaultValue;
    private final Map<String, V> map;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class ImmutableDomainWildcardMapping<V> implements Mapping<String, V> {
        private static final String REPR_HEADER = "ImmutableDomainWildcardMapping(default: ";
        private static final String REPR_MAP_CLOSING = ")";
        private static final String REPR_MAP_OPENING = ", map: ";
        private final V defaultValue;
        private final Map<String, V> map;

        public ImmutableDomainWildcardMapping(V v, Map<String, V> map) {
            this.defaultValue = v;
            this.map = new LinkedHashMap(map);
        }

        public static String normalize(String str) {
            return DomainNameMapping.normalizeHostname(str);
        }

        @Override // io.netty.util.Mapping
        public V map(String str) {
            V v;
            if (str != null) {
                String strNormalize = normalize(str);
                V v2 = this.map.get(strNormalize);
                if (v2 != null) {
                    return v2;
                }
                int iIndexOf = strNormalize.indexOf(46);
                if (iIndexOf != -1 && (v = this.map.get(strNormalize.substring(iIndexOf))) != null) {
                    return v;
                }
            }
            return this.defaultValue;
        }

        public String toString() {
            StringBuilder sbN = coi.n(REPR_HEADER);
            sbN.append(this.defaultValue);
            sbN.append(", map: {");
            for (Map.Entry<String, V> entry : this.map.entrySet()) {
                String key = entry.getKey();
                if (key.charAt(0) == '.') {
                    key = "*".concat(key);
                }
                sbN.append(key);
                sbN.append('=');
                sbN.append(entry.getValue());
                sbN.append(", ");
            }
            sbN.setLength(sbN.length() - 2);
            sbN.append(CoreConstants.CURLY_RIGHT);
            sbN.append(REPR_MAP_CLOSING);
            return sbN.toString();
        }
    }

    public DomainWildcardMappingBuilder(int i, V v) {
        this.defaultValue = (V) ObjectUtil.checkNotNull(v, "defaultValue");
        this.map = new LinkedHashMap(i);
    }

    private String normalizeHostName(String str) {
        ObjectUtil.checkNotNull(str, "hostname");
        if (str.isEmpty() || str.charAt(0) == '.') {
            k530.l(d6e.B("Hostname '", str, "' not valid"));
            return null;
        }
        String strNormalize = ImmutableDomainWildcardMapping.normalize((String) ObjectUtil.checkNotNull(str, "hostname"));
        if (strNormalize.charAt(0) != '*') {
            return strNormalize;
        }
        if (strNormalize.length() >= 3 && strNormalize.charAt(1) == '.') {
            return strNormalize.substring(1);
        }
        k530.l(d6e.B("Wildcard Hostname '", strNormalize, "'not valid"));
        return null;
    }

    public DomainWildcardMappingBuilder<V> add(String str, V v) {
        this.map.put(normalizeHostName(str), (V) ObjectUtil.checkNotNull(v, "output"));
        return this;
    }

    public Mapping<String, V> build() {
        return new ImmutableDomainWildcardMapping(this.defaultValue, this.map);
    }

    public DomainWildcardMappingBuilder(V v) {
        this(4, v);
    }
}
