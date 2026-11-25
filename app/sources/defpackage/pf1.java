package defpackage;

import com.alltrails.alltrails.R;
import java.util.List;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pf1 implements qf1 {
    public final String a;
    public final ef1 b;
    public final List c;

    public pf1(String str) {
        str.getClass();
        this.a = str;
        this.b = new ef1(R.string.styled_stat_percentage_label);
        this.c = a.c(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pf1) && Intrinsics.f(this.a, ((pf1) obj).a);
    }

    @Override // defpackage.qf1
    public final List getArguments() {
        return this.c;
    }

    @Override // defpackage.qf1
    public final gf1 getLabel() {
        return this.b;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return d6e.B("Percentage(value=", this.a, ")");
    }
}
