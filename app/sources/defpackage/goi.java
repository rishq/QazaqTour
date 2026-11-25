package defpackage;

import com.qazaqtour.qazaqtour.ui.content.ListId;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class goi extends ji6 {
    public final goi a(Integer num) {
        int iC = coi.C(this);
        if (iC != 0) {
            if (iC == 1 || iC == 2) {
                return this;
            }
            k530.a();
            return null;
        }
        doi doiVar = (doi) this;
        fy10 fy10VarK = doiVar.k();
        fy10VarK.setOrder(num);
        fy10VarK.setNeedsReorder(true);
        return doi.j(doiVar, false, fy10VarK, num, null, 927);
    }

    public abstract String b();

    public abstract pm9 c();

    public boolean d() {
        return false;
    }

    public boolean e() {
        return false;
    }

    public abstract ListId f();

    public abstract String g();

    public Integer h() {
        return null;
    }

    public boolean i() {
        return false;
    }
}
