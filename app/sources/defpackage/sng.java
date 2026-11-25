package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sng {
    public final /* synthetic */ pmk a;

    public sng() {
        pmk pmkVar = pmk.Default;
        pmkVar.getClass();
        this.a = pmkVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sng) && this.a == ((sng) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode() + (Boolean.hashCode(true) * 31);
    }

    public final String toString() {
        return "InputStandardization(standardizationRequested=true, maximumResolution=" + this.a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
