package defpackage;

import java.util.Properties;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q37 implements y37 {
    public final Properties a;

    public q37(Properties properties) {
        this.a = properties;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q37) && this.a.equals(((q37) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ConfigPropertiesLoaded(properties=" + this.a + ")";
    }
}
