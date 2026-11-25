package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uon implements yon {
    public static final uon a = new uon();
    public static final wnn b = wnn.INCORRECT_DESCRIPTION;
    public static final int c = R.string.observation_report_issue_incorrect_description;
    public static final son d = son.a;

    @Override // defpackage.yon
    public final int a() {
        return c;
    }

    @Override // defpackage.yon
    public final ton b() {
        return d;
    }

    @Override // defpackage.yon
    public final wnn c() {
        return b;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof uon);
    }

    public final int hashCode() {
        return 1302518058;
    }

    public final String toString() {
        return "IncorrectDescription";
    }
}
