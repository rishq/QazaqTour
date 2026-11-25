package defpackage;

import java.io.IOException;
import java.io.Serializable;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class veg implements Serializable, cbt {
    public final int b;

    public veg(int i) {
        this.b = i;
    }

    public final reg a(rk5 rk5Var) throws XmlPullParserException, IOException {
        wce wceVar = (wce) rk5Var;
        wceVar.F0(-1360784960);
        if (!(this instanceof veg)) {
            k530.a();
            return null;
        }
        reg regVarB0 = jq6.b0(wceVar, this.b);
        wceVar.C();
        return regVarB0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof veg) && this.b == ((veg) obj).b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b);
    }

    public final String toString() {
        return d6e.h(this.b, "ResourceBased(drawableResourceId=", ")");
    }
}
