package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cde {
    public static final Pattern c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public int a = -1;
    public int b = -1;

    public final boolean a(String str) {
        Matcher matcher = c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String strGroup = matcher.group(1);
            String str2 = va20.a;
            int i = Integer.parseInt(strGroup, 16);
            int i2 = Integer.parseInt(matcher.group(2), 16);
            if (i <= 0 && i2 <= 0) {
                return false;
            }
            this.a = i;
            this.b = i2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0081  */
    public final void b(f2l f2lVar) {
        e2l e2lVar;
        f2lVar.getClass();
        nfg nfgVarS = sfg.s();
        e2l[] e2lVarArr = f2lVar.a;
        int length = e2lVarArr.length;
        int i = 0;
        while (true) {
            e2l e2lVar2 = null;
            if (i >= length) {
                break;
            }
            e2l e2lVar3 = e2lVarArr[i];
            if (u15.class.isAssignableFrom(e2lVar3.getClass())) {
                e2l e2lVar4 = (e2l) u15.class.cast(e2lVar3);
                if (((u15) e2lVar4).c.equals("iTunSMPB")) {
                    e2lVar2 = e2lVar4;
                }
            }
            if (e2lVar2 != null) {
                nfgVarS.b(e2lVar2);
            }
            i++;
        }
        ofg ofgVarListIterator = nfgVarS.g().listIterator(0);
        while (ofgVarListIterator.hasNext()) {
            if (a(((u15) ofgVarListIterator.next()).d)) {
                return;
            }
        }
        on8 on8Var = new on8((byte) 2);
        nfg nfgVarS2 = sfg.s();
        for (e2l e2lVar5 : f2lVar.a) {
            if (txg.class.isAssignableFrom(e2lVar5.getClass())) {
                e2lVar = (e2l) txg.class.cast(e2lVar5);
                if (!on8Var.apply(e2lVar)) {
                    e2lVar = null;
                }
            } else {
                e2lVar = null;
            }
            if (e2lVar != null) {
                nfgVarS2.b(e2lVar);
            }
        }
        ofg ofgVarListIterator2 = nfgVarS2.g().listIterator(0);
        while (ofgVarListIterator2.hasNext() && !a(((txg) ofgVarListIterator2.next()).d)) {
        }
    }
}
