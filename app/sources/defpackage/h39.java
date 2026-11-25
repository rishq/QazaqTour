package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class h39 {
    public static final uat a;
    public static final uat b;
    public static final uat c;
    public static final kqd d;
    public static final kqd e;

    static {
        uat uatVarA = hzg.a(R.font.qazaqtouraeonik_regular, grd.c);
        a = uatVarA;
        uat uatVarA2 = hzg.a(R.font.qazaqtouraeonik_medium, grd.d);
        b = uatVarA2;
        uat uatVarA3 = hzg.a(R.font.qazaqtouraeonik_semibold, grd.e);
        c = uatVarA3;
        List listAsList = Arrays.asList(uatVarA, uatVarA2, uatVarA3);
        listAsList.getClass();
        d = new kqd(listAsList);
        List listAsList2 = Arrays.asList(uatVarA, uatVarA2, uatVarA3);
        listAsList2.getClass();
        e = new kqd(listAsList2);
    }
}
