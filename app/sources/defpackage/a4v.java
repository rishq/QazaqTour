package defpackage;

import com.qazaqtour.model.filter.Filter;
import com.qazaqtour.model.filter.FilterKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a4v {
    /* JADX WARN: Multi-variable type inference failed */
    public static final y3v a(yob yobVar, boolean z) {
        Long lValueOf;
        String queryId;
        y60 y60Var;
        x60 x60Var;
        y60 y60Var2;
        yobVar.getClass();
        dpb dpbVar = yobVar.b;
        String str = yobVar.i;
        String str2 = yobVar.f;
        String str3 = yobVar.a;
        veb vebVar = yobVar.e;
        switch (z3v.a[dpbVar.ordinal()]) {
            case 1:
                String str4 = yobVar.a;
                ysb ysbVar = yobVar.d;
                String str5 = yobVar.f;
                String str6 = str != null ? str : "";
                v3v v3vVar = null;
                String objectId = yobVar.getObjectId();
                if (ysbVar == null || (y60Var2 = ysbVar.c) == null) {
                    lValueOf = vebVar != null ? vebVar.a : null;
                } else {
                    lValueOf = Long.valueOf(y60Var2.b);
                }
                if (ysbVar == null || (y60Var = ysbVar.c) == null || (x60Var = y60Var.c) == null || (queryId = x60Var.b) == null) {
                    queryId = vebVar != null ? vebVar.getQueryId() : null;
                }
                epb epbVar = yobVar.v;
                v3v v3vVar2 = v3vVar;
                if (epbVar != null) {
                    String str7 = epbVar.a;
                    Double d = epbVar.b;
                    String str8 = epbVar.c;
                    Object objA = v3vVar;
                    if (str8 != null) {
                        g600.Companion.getClass();
                        objA = a600.a(str8);
                    }
                    v3vVar2 = new v3v(str7, d, objA, epbVar.d, Boolean.valueOf(z), epbVar.e, epbVar.f);
                }
                return new x3v(str4, str5, objectId, str6, lValueOf, queryId, v3vVar2);
            case 2:
                return new t3v(yobVar.a, yobVar.f, yobVar.getObjectId(), str == null ? "" : str, vebVar != null ? vebVar.a : null, vebVar != null ? vebVar.getQueryId() : null, yobVar.l, vebVar != null ? vebVar.k : null, vebVar != null ? vebVar.l : null, vebVar != null ? vebVar.j : null, yobVar.w);
            case 3:
                return new s3v(yobVar.a, yobVar.f, yobVar.getObjectId(), str == null ? "" : str, vebVar != null ? vebVar.a : null, vebVar != null ? vebVar.getQueryId() : null, yobVar.l, yobVar.m, yobVar.k, yobVar.w);
            case 4:
                return new u3v(yobVar.a, yobVar.f, yobVar.getObjectId(), str == null ? "" : str, vebVar != null ? vebVar.a : null, vebVar != null ? vebVar.getQueryId() : null, yobVar.h);
            case 5:
                String filterAttributeDescription = null;
                String str9 = yobVar.a;
                String str10 = yobVar.f;
                String objectId2 = yobVar.getObjectId();
                String queryId2 = vebVar != null ? vebVar.getQueryId() : null;
                Filter filter = yobVar.g;
                if (filter != null) {
                    filterAttributeDescription = FilterKt.toFilterAttributeDescription(filter);
                }
                return new o3v(str9, str10, objectId2, queryId2, filterAttributeDescription, yobVar.g);
            case 6:
                return new p3v(yobVar.a, yobVar.f, yobVar.getObjectId(), yobVar.j, yobVar.k);
            case 7:
                return new w3v(str3, str2, yobVar.getObjectId(), yobVar.x);
            case 8:
                return new n3v(str3, str2, yobVar.getObjectId(), yobVar.y);
            case 9:
                return new r3v(str3, str2, yobVar.getObjectId(), yobVar.h);
            case 10:
                return new q3v(str3, str2, yobVar.getObjectId());
            default:
                k530.a();
                return null;
        }
    }
}
