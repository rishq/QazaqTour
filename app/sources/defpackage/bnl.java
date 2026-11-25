package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchGroup;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bnl {
    public static final Regex q = new Regex("^[a-zA-Z]+[+\\w\\-.]*:");
    public static final Regex r = new Regex("\\{(.+?)\\}");
    public static final Regex s = new Regex("http[s]?://");
    public static final Regex t = new Regex(".*");
    public static final Regex u = new Regex("([^/]*?|)");
    public static final Regex v = new Regex("^[^?#]+\\?([^#]*).*");
    public final String a;
    public final String b;
    public final String c;
    public final ArrayList d;
    public final String e;
    public final v2y f;
    public final v2y g;
    public final xvh h;
    public boolean i;
    public final xvh j;
    public final xvh k;
    public final xvh l;
    public final v2y m;
    public final String n;
    public final v2y o;
    public final boolean p;

    public bnl(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        final byte b = 0;
        this.f = myh.b(new Function0(this) { // from class: yml
            public final /* synthetic */ bnl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                byte b2 = b;
                bnl bnlVar = this.c;
                switch (b2) {
                    case 0:
                        String str4 = bnlVar.e;
                        if (str4 != null) {
                            return new Regex(str4, gps.IGNORE_CASE);
                        }
                        return null;
                    case 1:
                        String str5 = bnlVar.a;
                        return Boolean.valueOf(str5 != null && bnl.v.f(str5));
                    case 2:
                        String str6 = bnlVar.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) bnlVar.g.getValue()).booleanValue()) {
                            str6.getClass();
                            Uri uriS = qri.S(str6);
                            for (String str7 : uriS.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uriS.getQueryParameters(str7);
                                if (queryParameters.size() > 1) {
                                    wg3.l(u.k("Query parameter ", str7, " must only be present once in ", str6, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str8 = (String) CollectionsKt.firstOrNull(queryParameters);
                                if (str8 == null) {
                                    bnlVar.i = true;
                                    str8 = str7;
                                }
                                anl anlVar = new anl();
                                int i = 0;
                                for (alk alkVarB = Regex.b(bnl.r, str8); alkVarB != null; alkVarB = alkVarB.next()) {
                                    MatchGroup matchGroupF = alkVarB.c.f(1);
                                    matchGroupF.getClass();
                                    anlVar.a(matchGroupF.getA());
                                    if (alkVarB.c().b > i) {
                                        String strSubstring = str8.substring(i, alkVarB.c().b);
                                        Regex.c.getClass();
                                        String strQuote = Pattern.quote(strSubstring);
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = alkVarB.c().c + 1;
                                }
                                if (i < str8.length()) {
                                    cps cpsVar = Regex.c;
                                    String strSubstring2 = str8.substring(i);
                                    cpsVar.getClass();
                                    String strQuote2 = Pattern.quote(strSubstring2);
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                anlVar.d(bnl.g(sb.toString()));
                                linkedHashMap.put(str7, anlVar);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str9 = bnlVar.a;
                        if (str9 == null || qri.S(str9).getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        String fragment = qri.S(str9).getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        bnl.a(fragment, sb2, arrayList2);
                        return new Pair(arrayList2, sb2.toString());
                    case 4:
                        Pair pair = (Pair) bnlVar.j.getValue();
                        return (pair == null || (list = (List) pair.b) == null) ? new ArrayList() : list;
                    case 5:
                        Pair pair2 = (Pair) bnlVar.j.getValue();
                        if (pair2 != null) {
                            return (String) pair2.c;
                        }
                        return null;
                    case 6:
                        String str10 = (String) bnlVar.l.getValue();
                        if (str10 != null) {
                            return new Regex(str10, gps.IGNORE_CASE);
                        }
                        return null;
                    default:
                        String str11 = bnlVar.n;
                        if (str11 != null) {
                            return new Regex(str11);
                        }
                        return null;
                }
            }
        });
        final char c = 1 == true ? 1 : 0;
        this.g = myh.b(new Function0(this) { // from class: yml
            public final /* synthetic */ bnl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                byte b2 = c;
                bnl bnlVar = this.c;
                switch (b2) {
                    case 0:
                        String str4 = bnlVar.e;
                        if (str4 != null) {
                            return new Regex(str4, gps.IGNORE_CASE);
                        }
                        return null;
                    case 1:
                        String str5 = bnlVar.a;
                        return Boolean.valueOf(str5 != null && bnl.v.f(str5));
                    case 2:
                        String str6 = bnlVar.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) bnlVar.g.getValue()).booleanValue()) {
                            str6.getClass();
                            Uri uriS = qri.S(str6);
                            for (String str7 : uriS.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uriS.getQueryParameters(str7);
                                if (queryParameters.size() > 1) {
                                    wg3.l(u.k("Query parameter ", str7, " must only be present once in ", str6, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str8 = (String) CollectionsKt.firstOrNull(queryParameters);
                                if (str8 == null) {
                                    bnlVar.i = true;
                                    str8 = str7;
                                }
                                anl anlVar = new anl();
                                int i = 0;
                                for (alk alkVarB = Regex.b(bnl.r, str8); alkVarB != null; alkVarB = alkVarB.next()) {
                                    MatchGroup matchGroupF = alkVarB.c.f(1);
                                    matchGroupF.getClass();
                                    anlVar.a(matchGroupF.getA());
                                    if (alkVarB.c().b > i) {
                                        String strSubstring = str8.substring(i, alkVarB.c().b);
                                        Regex.c.getClass();
                                        String strQuote = Pattern.quote(strSubstring);
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = alkVarB.c().c + 1;
                                }
                                if (i < str8.length()) {
                                    cps cpsVar = Regex.c;
                                    String strSubstring2 = str8.substring(i);
                                    cpsVar.getClass();
                                    String strQuote2 = Pattern.quote(strSubstring2);
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                anlVar.d(bnl.g(sb.toString()));
                                linkedHashMap.put(str7, anlVar);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str9 = bnlVar.a;
                        if (str9 == null || qri.S(str9).getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        String fragment = qri.S(str9).getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        bnl.a(fragment, sb2, arrayList2);
                        return new Pair(arrayList2, sb2.toString());
                    case 4:
                        Pair pair = (Pair) bnlVar.j.getValue();
                        return (pair == null || (list = (List) pair.b) == null) ? new ArrayList() : list;
                    case 5:
                        Pair pair2 = (Pair) bnlVar.j.getValue();
                        if (pair2 != null) {
                            return (String) pair2.c;
                        }
                        return null;
                    case 6:
                        String str10 = (String) bnlVar.l.getValue();
                        if (str10 != null) {
                            return new Regex(str10, gps.IGNORE_CASE);
                        }
                        return null;
                    default:
                        String str11 = bnlVar.n;
                        if (str11 != null) {
                            return new Regex(str11);
                        }
                        return null;
                }
            }
        });
        f2i f2iVar = f2i.NONE;
        final byte b2 = 2;
        this.h = myh.a(f2iVar, new Function0(this) { // from class: yml
            public final /* synthetic */ bnl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                byte b3 = b2;
                bnl bnlVar = this.c;
                switch (b3) {
                    case 0:
                        String str4 = bnlVar.e;
                        if (str4 != null) {
                            return new Regex(str4, gps.IGNORE_CASE);
                        }
                        return null;
                    case 1:
                        String str5 = bnlVar.a;
                        return Boolean.valueOf(str5 != null && bnl.v.f(str5));
                    case 2:
                        String str6 = bnlVar.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) bnlVar.g.getValue()).booleanValue()) {
                            str6.getClass();
                            Uri uriS = qri.S(str6);
                            for (String str7 : uriS.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uriS.getQueryParameters(str7);
                                if (queryParameters.size() > 1) {
                                    wg3.l(u.k("Query parameter ", str7, " must only be present once in ", str6, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str8 = (String) CollectionsKt.firstOrNull(queryParameters);
                                if (str8 == null) {
                                    bnlVar.i = true;
                                    str8 = str7;
                                }
                                anl anlVar = new anl();
                                int i = 0;
                                for (alk alkVarB = Regex.b(bnl.r, str8); alkVarB != null; alkVarB = alkVarB.next()) {
                                    MatchGroup matchGroupF = alkVarB.c.f(1);
                                    matchGroupF.getClass();
                                    anlVar.a(matchGroupF.getA());
                                    if (alkVarB.c().b > i) {
                                        String strSubstring = str8.substring(i, alkVarB.c().b);
                                        Regex.c.getClass();
                                        String strQuote = Pattern.quote(strSubstring);
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = alkVarB.c().c + 1;
                                }
                                if (i < str8.length()) {
                                    cps cpsVar = Regex.c;
                                    String strSubstring2 = str8.substring(i);
                                    cpsVar.getClass();
                                    String strQuote2 = Pattern.quote(strSubstring2);
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                anlVar.d(bnl.g(sb.toString()));
                                linkedHashMap.put(str7, anlVar);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str9 = bnlVar.a;
                        if (str9 == null || qri.S(str9).getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        String fragment = qri.S(str9).getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        bnl.a(fragment, sb2, arrayList2);
                        return new Pair(arrayList2, sb2.toString());
                    case 4:
                        Pair pair = (Pair) bnlVar.j.getValue();
                        return (pair == null || (list = (List) pair.b) == null) ? new ArrayList() : list;
                    case 5:
                        Pair pair2 = (Pair) bnlVar.j.getValue();
                        if (pair2 != null) {
                            return (String) pair2.c;
                        }
                        return null;
                    case 6:
                        String str10 = (String) bnlVar.l.getValue();
                        if (str10 != null) {
                            return new Regex(str10, gps.IGNORE_CASE);
                        }
                        return null;
                    default:
                        String str11 = bnlVar.n;
                        if (str11 != null) {
                            return new Regex(str11);
                        }
                        return null;
                }
            }
        });
        final byte b3 = 3;
        this.j = myh.a(f2iVar, new Function0(this) { // from class: yml
            public final /* synthetic */ bnl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                byte b4 = b3;
                bnl bnlVar = this.c;
                switch (b4) {
                    case 0:
                        String str4 = bnlVar.e;
                        if (str4 != null) {
                            return new Regex(str4, gps.IGNORE_CASE);
                        }
                        return null;
                    case 1:
                        String str5 = bnlVar.a;
                        return Boolean.valueOf(str5 != null && bnl.v.f(str5));
                    case 2:
                        String str6 = bnlVar.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) bnlVar.g.getValue()).booleanValue()) {
                            str6.getClass();
                            Uri uriS = qri.S(str6);
                            for (String str7 : uriS.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uriS.getQueryParameters(str7);
                                if (queryParameters.size() > 1) {
                                    wg3.l(u.k("Query parameter ", str7, " must only be present once in ", str6, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str8 = (String) CollectionsKt.firstOrNull(queryParameters);
                                if (str8 == null) {
                                    bnlVar.i = true;
                                    str8 = str7;
                                }
                                anl anlVar = new anl();
                                int i = 0;
                                for (alk alkVarB = Regex.b(bnl.r, str8); alkVarB != null; alkVarB = alkVarB.next()) {
                                    MatchGroup matchGroupF = alkVarB.c.f(1);
                                    matchGroupF.getClass();
                                    anlVar.a(matchGroupF.getA());
                                    if (alkVarB.c().b > i) {
                                        String strSubstring = str8.substring(i, alkVarB.c().b);
                                        Regex.c.getClass();
                                        String strQuote = Pattern.quote(strSubstring);
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = alkVarB.c().c + 1;
                                }
                                if (i < str8.length()) {
                                    cps cpsVar = Regex.c;
                                    String strSubstring2 = str8.substring(i);
                                    cpsVar.getClass();
                                    String strQuote2 = Pattern.quote(strSubstring2);
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                anlVar.d(bnl.g(sb.toString()));
                                linkedHashMap.put(str7, anlVar);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str9 = bnlVar.a;
                        if (str9 == null || qri.S(str9).getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        String fragment = qri.S(str9).getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        bnl.a(fragment, sb2, arrayList2);
                        return new Pair(arrayList2, sb2.toString());
                    case 4:
                        Pair pair = (Pair) bnlVar.j.getValue();
                        return (pair == null || (list = (List) pair.b) == null) ? new ArrayList() : list;
                    case 5:
                        Pair pair2 = (Pair) bnlVar.j.getValue();
                        if (pair2 != null) {
                            return (String) pair2.c;
                        }
                        return null;
                    case 6:
                        String str10 = (String) bnlVar.l.getValue();
                        if (str10 != null) {
                            return new Regex(str10, gps.IGNORE_CASE);
                        }
                        return null;
                    default:
                        String str11 = bnlVar.n;
                        if (str11 != null) {
                            return new Regex(str11);
                        }
                        return null;
                }
            }
        });
        final byte b4 = 4;
        this.k = myh.a(f2iVar, new Function0(this) { // from class: yml
            public final /* synthetic */ bnl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                byte b5 = b4;
                bnl bnlVar = this.c;
                switch (b5) {
                    case 0:
                        String str4 = bnlVar.e;
                        if (str4 != null) {
                            return new Regex(str4, gps.IGNORE_CASE);
                        }
                        return null;
                    case 1:
                        String str5 = bnlVar.a;
                        return Boolean.valueOf(str5 != null && bnl.v.f(str5));
                    case 2:
                        String str6 = bnlVar.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) bnlVar.g.getValue()).booleanValue()) {
                            str6.getClass();
                            Uri uriS = qri.S(str6);
                            for (String str7 : uriS.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uriS.getQueryParameters(str7);
                                if (queryParameters.size() > 1) {
                                    wg3.l(u.k("Query parameter ", str7, " must only be present once in ", str6, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str8 = (String) CollectionsKt.firstOrNull(queryParameters);
                                if (str8 == null) {
                                    bnlVar.i = true;
                                    str8 = str7;
                                }
                                anl anlVar = new anl();
                                int i = 0;
                                for (alk alkVarB = Regex.b(bnl.r, str8); alkVarB != null; alkVarB = alkVarB.next()) {
                                    MatchGroup matchGroupF = alkVarB.c.f(1);
                                    matchGroupF.getClass();
                                    anlVar.a(matchGroupF.getA());
                                    if (alkVarB.c().b > i) {
                                        String strSubstring = str8.substring(i, alkVarB.c().b);
                                        Regex.c.getClass();
                                        String strQuote = Pattern.quote(strSubstring);
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = alkVarB.c().c + 1;
                                }
                                if (i < str8.length()) {
                                    cps cpsVar = Regex.c;
                                    String strSubstring2 = str8.substring(i);
                                    cpsVar.getClass();
                                    String strQuote2 = Pattern.quote(strSubstring2);
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                anlVar.d(bnl.g(sb.toString()));
                                linkedHashMap.put(str7, anlVar);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str9 = bnlVar.a;
                        if (str9 == null || qri.S(str9).getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        String fragment = qri.S(str9).getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        bnl.a(fragment, sb2, arrayList2);
                        return new Pair(arrayList2, sb2.toString());
                    case 4:
                        Pair pair = (Pair) bnlVar.j.getValue();
                        return (pair == null || (list = (List) pair.b) == null) ? new ArrayList() : list;
                    case 5:
                        Pair pair2 = (Pair) bnlVar.j.getValue();
                        if (pair2 != null) {
                            return (String) pair2.c;
                        }
                        return null;
                    case 6:
                        String str10 = (String) bnlVar.l.getValue();
                        if (str10 != null) {
                            return new Regex(str10, gps.IGNORE_CASE);
                        }
                        return null;
                    default:
                        String str11 = bnlVar.n;
                        if (str11 != null) {
                            return new Regex(str11);
                        }
                        return null;
                }
            }
        });
        final byte b5 = 5;
        this.l = myh.a(f2iVar, new Function0(this) { // from class: yml
            public final /* synthetic */ bnl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                byte b6 = b5;
                bnl bnlVar = this.c;
                switch (b6) {
                    case 0:
                        String str4 = bnlVar.e;
                        if (str4 != null) {
                            return new Regex(str4, gps.IGNORE_CASE);
                        }
                        return null;
                    case 1:
                        String str5 = bnlVar.a;
                        return Boolean.valueOf(str5 != null && bnl.v.f(str5));
                    case 2:
                        String str6 = bnlVar.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) bnlVar.g.getValue()).booleanValue()) {
                            str6.getClass();
                            Uri uriS = qri.S(str6);
                            for (String str7 : uriS.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uriS.getQueryParameters(str7);
                                if (queryParameters.size() > 1) {
                                    wg3.l(u.k("Query parameter ", str7, " must only be present once in ", str6, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str8 = (String) CollectionsKt.firstOrNull(queryParameters);
                                if (str8 == null) {
                                    bnlVar.i = true;
                                    str8 = str7;
                                }
                                anl anlVar = new anl();
                                int i = 0;
                                for (alk alkVarB = Regex.b(bnl.r, str8); alkVarB != null; alkVarB = alkVarB.next()) {
                                    MatchGroup matchGroupF = alkVarB.c.f(1);
                                    matchGroupF.getClass();
                                    anlVar.a(matchGroupF.getA());
                                    if (alkVarB.c().b > i) {
                                        String strSubstring = str8.substring(i, alkVarB.c().b);
                                        Regex.c.getClass();
                                        String strQuote = Pattern.quote(strSubstring);
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = alkVarB.c().c + 1;
                                }
                                if (i < str8.length()) {
                                    cps cpsVar = Regex.c;
                                    String strSubstring2 = str8.substring(i);
                                    cpsVar.getClass();
                                    String strQuote2 = Pattern.quote(strSubstring2);
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                anlVar.d(bnl.g(sb.toString()));
                                linkedHashMap.put(str7, anlVar);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str9 = bnlVar.a;
                        if (str9 == null || qri.S(str9).getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        String fragment = qri.S(str9).getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        bnl.a(fragment, sb2, arrayList2);
                        return new Pair(arrayList2, sb2.toString());
                    case 4:
                        Pair pair = (Pair) bnlVar.j.getValue();
                        return (pair == null || (list = (List) pair.b) == null) ? new ArrayList() : list;
                    case 5:
                        Pair pair2 = (Pair) bnlVar.j.getValue();
                        if (pair2 != null) {
                            return (String) pair2.c;
                        }
                        return null;
                    case 6:
                        String str10 = (String) bnlVar.l.getValue();
                        if (str10 != null) {
                            return new Regex(str10, gps.IGNORE_CASE);
                        }
                        return null;
                    default:
                        String str11 = bnlVar.n;
                        if (str11 != null) {
                            return new Regex(str11);
                        }
                        return null;
                }
            }
        });
        final byte b6 = 6;
        this.m = myh.b(new Function0(this) { // from class: yml
            public final /* synthetic */ bnl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                byte b7 = b6;
                bnl bnlVar = this.c;
                switch (b7) {
                    case 0:
                        String str4 = bnlVar.e;
                        if (str4 != null) {
                            return new Regex(str4, gps.IGNORE_CASE);
                        }
                        return null;
                    case 1:
                        String str5 = bnlVar.a;
                        return Boolean.valueOf(str5 != null && bnl.v.f(str5));
                    case 2:
                        String str6 = bnlVar.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) bnlVar.g.getValue()).booleanValue()) {
                            str6.getClass();
                            Uri uriS = qri.S(str6);
                            for (String str7 : uriS.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uriS.getQueryParameters(str7);
                                if (queryParameters.size() > 1) {
                                    wg3.l(u.k("Query parameter ", str7, " must only be present once in ", str6, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str8 = (String) CollectionsKt.firstOrNull(queryParameters);
                                if (str8 == null) {
                                    bnlVar.i = true;
                                    str8 = str7;
                                }
                                anl anlVar = new anl();
                                int i = 0;
                                for (alk alkVarB = Regex.b(bnl.r, str8); alkVarB != null; alkVarB = alkVarB.next()) {
                                    MatchGroup matchGroupF = alkVarB.c.f(1);
                                    matchGroupF.getClass();
                                    anlVar.a(matchGroupF.getA());
                                    if (alkVarB.c().b > i) {
                                        String strSubstring = str8.substring(i, alkVarB.c().b);
                                        Regex.c.getClass();
                                        String strQuote = Pattern.quote(strSubstring);
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = alkVarB.c().c + 1;
                                }
                                if (i < str8.length()) {
                                    cps cpsVar = Regex.c;
                                    String strSubstring2 = str8.substring(i);
                                    cpsVar.getClass();
                                    String strQuote2 = Pattern.quote(strSubstring2);
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                anlVar.d(bnl.g(sb.toString()));
                                linkedHashMap.put(str7, anlVar);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str9 = bnlVar.a;
                        if (str9 == null || qri.S(str9).getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        String fragment = qri.S(str9).getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        bnl.a(fragment, sb2, arrayList2);
                        return new Pair(arrayList2, sb2.toString());
                    case 4:
                        Pair pair = (Pair) bnlVar.j.getValue();
                        return (pair == null || (list = (List) pair.b) == null) ? new ArrayList() : list;
                    case 5:
                        Pair pair2 = (Pair) bnlVar.j.getValue();
                        if (pair2 != null) {
                            return (String) pair2.c;
                        }
                        return null;
                    case 6:
                        String str10 = (String) bnlVar.l.getValue();
                        if (str10 != null) {
                            return new Regex(str10, gps.IGNORE_CASE);
                        }
                        return null;
                    default:
                        String str11 = bnlVar.n;
                        if (str11 != null) {
                            return new Regex(str11);
                        }
                        return null;
                }
            }
        });
        final byte b7 = 7;
        this.o = myh.b(new Function0(this) { // from class: yml
            public final /* synthetic */ bnl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                byte b8 = b7;
                bnl bnlVar = this.c;
                switch (b8) {
                    case 0:
                        String str4 = bnlVar.e;
                        if (str4 != null) {
                            return new Regex(str4, gps.IGNORE_CASE);
                        }
                        return null;
                    case 1:
                        String str5 = bnlVar.a;
                        return Boolean.valueOf(str5 != null && bnl.v.f(str5));
                    case 2:
                        String str6 = bnlVar.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) bnlVar.g.getValue()).booleanValue()) {
                            str6.getClass();
                            Uri uriS = qri.S(str6);
                            for (String str7 : uriS.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uriS.getQueryParameters(str7);
                                if (queryParameters.size() > 1) {
                                    wg3.l(u.k("Query parameter ", str7, " must only be present once in ", str6, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str8 = (String) CollectionsKt.firstOrNull(queryParameters);
                                if (str8 == null) {
                                    bnlVar.i = true;
                                    str8 = str7;
                                }
                                anl anlVar = new anl();
                                int i = 0;
                                for (alk alkVarB = Regex.b(bnl.r, str8); alkVarB != null; alkVarB = alkVarB.next()) {
                                    MatchGroup matchGroupF = alkVarB.c.f(1);
                                    matchGroupF.getClass();
                                    anlVar.a(matchGroupF.getA());
                                    if (alkVarB.c().b > i) {
                                        String strSubstring = str8.substring(i, alkVarB.c().b);
                                        Regex.c.getClass();
                                        String strQuote = Pattern.quote(strSubstring);
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i = alkVarB.c().c + 1;
                                }
                                if (i < str8.length()) {
                                    cps cpsVar = Regex.c;
                                    String strSubstring2 = str8.substring(i);
                                    cpsVar.getClass();
                                    String strQuote2 = Pattern.quote(strSubstring2);
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                anlVar.d(bnl.g(sb.toString()));
                                linkedHashMap.put(str7, anlVar);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str9 = bnlVar.a;
                        if (str9 == null || qri.S(str9).getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        String fragment = qri.S(str9).getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        bnl.a(fragment, sb2, arrayList2);
                        return new Pair(arrayList2, sb2.toString());
                    case 4:
                        Pair pair = (Pair) bnlVar.j.getValue();
                        return (pair == null || (list = (List) pair.b) == null) ? new ArrayList() : list;
                    case 5:
                        Pair pair2 = (Pair) bnlVar.j.getValue();
                        if (pair2 != null) {
                            return (String) pair2.c;
                        }
                        return null;
                    case 6:
                        String str10 = (String) bnlVar.l.getValue();
                        if (str10 != null) {
                            return new Regex(str10, gps.IGNORE_CASE);
                        }
                        return null;
                    default:
                        String str11 = bnlVar.n;
                        if (str11 != null) {
                            return new Regex(str11);
                        }
                        return null;
                }
            }
        });
        if (str != null) {
            StringBuilder sb = new StringBuilder("^");
            if (!q.a(str)) {
                sb.append(s.d());
            }
            alk alkVarB = Regex.b(new Regex("(\\?|#|$)"), str);
            if (alkVarB != null) {
                a(str.substring(0, alkVarB.c().b), sb, arrayList);
                this.p = (t.a(sb) || u.a(sb)) ? false : true;
                sb.append("($|(\\?(.)*)|(#(.)*))");
            }
            this.e = g(sb.toString());
        }
        if (str3 == null) {
            return;
        }
        if (!new Regex("^[\\s\\S]+/[\\s\\S]+$").f(str3)) {
            wg3.l(d6e.B("The given mimeType ", str3, " does not match to required \"type/subtype\" format"));
            throw null;
        }
        zml zmlVar = new zml(str3);
        this.n = c.q("^(" + zmlVar.b() + "|[*]+)/(" + zmlVar.a() + "|[*]+)$", "*|[*]", "[\\s\\S]", false);
    }

    public static void a(String str, StringBuilder sb, ArrayList arrayList) {
        int i = 0;
        for (alk alkVarB = Regex.b(r, str); alkVarB != null; alkVarB = alkVarB.next()) {
            MatchGroup matchGroupF = alkVarB.c.f(1);
            matchGroupF.getClass();
            arrayList.add(matchGroupF.getA());
            if (alkVarB.c().b > i) {
                cps cpsVar = Regex.c;
                String strSubstring = str.substring(i, alkVarB.c().b);
                cpsVar.getClass();
                String strQuote = Pattern.quote(strSubstring);
                strQuote.getClass();
                sb.append(strQuote);
            }
            sb.append(u.d());
            i = alkVarB.c().c + 1;
        }
        if (i < str.length()) {
            cps cpsVar2 = Regex.c;
            String strSubstring2 = str.substring(i);
            cpsVar2.getClass();
            String strQuote2 = Pattern.quote(strSubstring2);
            strQuote2.getClass();
            sb.append(strQuote2);
        }
    }

    public static String g(String str) {
        if (StringsKt.L(str, "\\Q", false) && StringsKt.L(str, "\\E", false)) {
            return c.q(str, ".*", "\\E.*\\Q", false);
        }
        return StringsKt.L(str, "\\.\\*", false) ? c.q(str, "\\.\\*", ".*", false) : str;
    }

    public final int b(Uri uri) {
        String str;
        if (uri == null || (str = this.a) == null) {
            return 0;
        }
        return CollectionsKt.Y(uri.getPathSegments(), qri.S(str).getPathSegments()).size();
    }

    public final ArrayList c() {
        Collection collectionValues = ((Map) this.h.getValue()).values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            oz4.w(arrayList, ((anl) it.next()).b());
        }
        return CollectionsKt.s0(CollectionsKt.s0(this.d, arrayList), (List) this.k.getValue());
    }

    public final Bundle d(Uri uri, LinkedHashMap linkedHashMap) {
        alk alkVarE;
        alk alkVarE2;
        String a;
        uri.getClass();
        Regex regex = (Regex) this.f.getValue();
        if (regex != null && (alkVarE = regex.e(uri.toString())) != null) {
            aaa.b.getClass();
            int i = 0;
            Bundle bundleX = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
            if (e(alkVarE, bundleX, linkedHashMap) && (!((Boolean) this.g.getValue()).booleanValue() || f(uri, bundleX, linkedHashMap))) {
                String fragment = uri.getFragment();
                Regex regex2 = (Regex) this.m.getValue();
                if (regex2 != null && (alkVarE2 = regex2.e(String.valueOf(fragment))) != null) {
                    List list = (List) this.k.getValue();
                    ArrayList arrayList = new ArrayList(jz4.q(10, list));
                    for (Object obj : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            iz4.p();
                            throw null;
                        }
                        String str = (String) obj;
                        MatchGroup matchGroupF = alkVarE2.c.f(i2);
                        String strI = (matchGroupF == null || (a = matchGroupF.getA()) == null) ? null : qri.I(a);
                        if (strI == null) {
                            strI = "";
                        }
                        mml mmlVar = (mml) linkedHashMap.get(str);
                        if (mmlVar != null) {
                            try {
                                mmlVar.a().d(str, strI, bundleX);
                            } catch (IllegalArgumentException unused) {
                            }
                        } else {
                            waj.f0(str, strI, bundleX);
                        }
                        arrayList.add(Unit.a);
                        i = i2;
                    }
                }
                if (bb20.k0(linkedHashMap, new vz(bundleX, (byte) 18)).isEmpty()) {
                    return bundleX;
                }
            }
        }
        return null;
    }

    public final boolean e(alk alkVar, Bundle bundle, LinkedHashMap linkedHashMap) {
        String a;
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        int i = 0;
        for (Object obj : arrayList) {
            int i2 = i + 1;
            String strI = null;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            String str = (String) obj;
            MatchGroup matchGroupF = alkVar.c.f(i2);
            if (matchGroupF != null && (a = matchGroupF.getA()) != null) {
                strI = qri.I(a);
            }
            if (strI == null) {
                strI = "";
            }
            mml mmlVar = (mml) linkedHashMap.get(str);
            if (mmlVar != null) {
                try {
                    mmlVar.a().d(str, strI, bundle);
                } catch (IllegalArgumentException unused) {
                    return false;
                }
            } else {
                waj.f0(str, strI, bundle);
            }
            arrayList2.add(Unit.a);
            i = i2;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof bnl)) {
            bnl bnlVar = (bnl) obj;
            if (Intrinsics.f(this.a, bnlVar.a) && Intrinsics.f(this.b, bnlVar.b) && Intrinsics.f(this.c, bnlVar.c)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [int] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r21v0, types: [java.util.LinkedHashMap] */
    public final boolean f(Uri uri, Bundle bundle, LinkedHashMap linkedHashMap) {
        Object objValueOf;
        boolean z;
        String query;
        for (Map.Entry entry : ((Map) this.h.getValue()).entrySet()) {
            String str = (String) entry.getKey();
            anl anlVar = (anl) entry.getValue();
            List<String> queryParameters = uri.getQueryParameters(str);
            if (this.i && (query = uri.getQuery()) != null && !query.equals(uri.toString())) {
                queryParameters = a.c(query);
            }
            aaa.b.getClass();
            boolean z2 = false;
            Bundle bundleX = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
            Iterator it = anlVar.b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String str2 = (String) it.next();
                mml mmlVar = (mml) linkedHashMap.get(str2);
                yol yolVarA = mmlVar != null ? mmlVar.a() : null;
                if ((yolVarA instanceof gz4) && !mmlVar.b()) {
                    gz4 gz4Var = (gz4) yolVarA;
                    gz4Var.g(bundleX, str2, gz4Var.j());
                }
            }
            for (String str3 : queryParameters) {
                String strC = anlVar.c();
                alk alkVarE = strC != null ? new Regex(strC).e(str3) : null;
                if (alkVarE == null) {
                    return z2;
                }
                ArrayList arrayListB = anlVar.b();
                ArrayList arrayList = new ArrayList(jz4.q(10, arrayListB));
                ?? r13 = z2;
                for (Object obj : arrayListB) {
                    int i = r13 + 1;
                    if (r13 < 0) {
                        iz4.p();
                        throw null;
                    }
                    String str4 = (String) obj;
                    MatchGroup matchGroupF = alkVarE.c.f(i);
                    String a = matchGroupF != null ? matchGroupF.getA() : null;
                    if (a == null) {
                        a = "";
                    }
                    mml mmlVar2 = (mml) linkedHashMap.get(str4);
                    try {
                        if (x9j.v(bundleX, str4)) {
                            if (x9j.v(bundleX, str4)) {
                                if (mmlVar2 != null) {
                                    yol yolVarA2 = mmlVar2.a();
                                    yolVarA2.c(bundleX, str4, a, yolVarA2.a(bundleX, str4));
                                }
                                z = false;
                            } else {
                                z = true;
                            }
                            objValueOf = Boolean.valueOf(z);
                        } else {
                            if (mmlVar2 != null) {
                                try {
                                    mmlVar2.a().d(str4, a, bundleX);
                                } catch (IllegalArgumentException unused) {
                                    objValueOf = Unit.a;
                                }
                            } else {
                                waj.f0(str4, a, bundleX);
                            }
                            objValueOf = Unit.a;
                        }
                    } catch (IllegalArgumentException unused2) {
                    }
                    arrayList.add(objValueOf);
                    r13 = i;
                    z2 = false;
                }
            }
            waj.a0(bundle, bundleX);
        }
        return true;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }
}
