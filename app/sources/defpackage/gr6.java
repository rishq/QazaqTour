package defpackage;

import android.util.Base64;
import android.util.JsonReader;
import ch.qos.logback.core.joran.action.Action;
import io.netty.handler.codec.http.HttpConstants;
import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gr6 {
    public static final un8 a;

    static {
        g9h g9hVar = new g9h();
        eo2 eo2Var = eo2.a;
        g9hVar.a(dr6.class, eo2Var);
        g9hVar.a(gr2.class, eo2Var);
        ko2 ko2Var = ko2.a;
        g9hVar.a(cr6.class, ko2Var);
        g9hVar.a(rr2.class, ko2Var);
        ho2 ho2Var = ho2.a;
        g9hVar.a(kq6.class, ho2Var);
        g9hVar.a(sr2.class, ho2Var);
        io2 io2Var = io2.a;
        g9hVar.a(jq6.class, io2Var);
        g9hVar.a(tr2.class, io2Var);
        ap2 ap2Var = ap2.a;
        g9hVar.a(br6.class, ap2Var);
        g9hVar.a(rs2.class, ap2Var);
        zo2 zo2Var = zo2.a;
        g9hVar.a(ar6.class, zo2Var);
        g9hVar.a(qs2.class, zo2Var);
        jo2 jo2Var = jo2.a;
        g9hVar.a(lq6.class, jo2Var);
        g9hVar.a(vr2.class, jo2Var);
        uo2 uo2Var = uo2.a;
        g9hVar.a(zq6.class, uo2Var);
        g9hVar.a(xr2.class, uo2Var);
        lo2 lo2Var = lo2.a;
        g9hVar.a(tq6.class, lo2Var);
        g9hVar.a(yr2.class, lo2Var);
        no2 no2Var = no2.a;
        g9hVar.a(rq6.class, no2Var);
        g9hVar.a(zr2.class, no2Var);
        qo2 qo2Var = qo2.a;
        g9hVar.a(qq6.class, qo2Var);
        g9hVar.a(ds2.class, qo2Var);
        ro2 ro2Var = ro2.a;
        g9hVar.a(pq6.class, ro2Var);
        g9hVar.a(fs2.class, ro2Var);
        oo2 oo2Var = oo2.a;
        g9hVar.a(nq6.class, oo2Var);
        g9hVar.a(bs2.class, oo2Var);
        co2 co2Var = co2.a;
        g9hVar.a(fq6.class, co2Var);
        g9hVar.a(jr2.class, co2Var);
        bo2 bo2Var = bo2.a;
        g9hVar.a(eq6.class, bo2Var);
        g9hVar.a(lr2.class, bo2Var);
        po2 po2Var = po2.a;
        g9hVar.a(oq6.class, po2Var);
        g9hVar.a(cs2.class, po2Var);
        mo2 mo2Var = mo2.a;
        g9hVar.a(mq6.class, mo2Var);
        g9hVar.a(as2.class, mo2Var);
        do2 do2Var = do2.a;
        g9hVar.a(gq6.class, do2Var);
        g9hVar.a(mr2.class, do2Var);
        so2 so2Var = so2.a;
        g9hVar.a(sq6.class, so2Var);
        g9hVar.a(hs2.class, so2Var);
        to2 to2Var = to2.a;
        g9hVar.a(uq6.class, to2Var);
        g9hVar.a(js2.class, to2Var);
        vo2 vo2Var = vo2.a;
        g9hVar.a(vq6.class, vo2Var);
        g9hVar.a(ks2.class, vo2Var);
        yo2 yo2Var = yo2.a;
        g9hVar.a(yq6.class, yo2Var);
        g9hVar.a(os2.class, yo2Var);
        wo2 wo2Var = wo2.a;
        g9hVar.a(xq6.class, wo2Var);
        g9hVar.a(ms2.class, wo2Var);
        xo2 xo2Var = xo2.a;
        g9hVar.a(wq6.class, xo2Var);
        g9hVar.a(ns2.class, xo2Var);
        fo2 fo2Var = fo2.a;
        g9hVar.a(iq6.class, fo2Var);
        g9hVar.a(or2.class, fo2Var);
        go2 go2Var = go2.a;
        g9hVar.a(hq6.class, go2Var);
        g9hVar.a(pr2.class, go2Var);
        g9hVar.e = true;
        a = new un8((Object) g9hVar, (byte) 26);
    }

    public static jr2 a(JsonReader jsonReader) throws IOException {
        ir2 ir2Var = new ir2();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "buildIdMappingForArch":
                    ir2Var.b(b(jsonReader, new oa6((byte) 12)));
                    break;
                case "pid":
                    ir2Var.d(jsonReader.nextInt());
                    break;
                case "pss":
                    ir2Var.f(jsonReader.nextLong());
                    break;
                case "rss":
                    ir2Var.h(jsonReader.nextLong());
                    break;
                case "timestamp":
                    ir2Var.i(jsonReader.nextLong());
                    break;
                case "processName":
                    ir2Var.e(jsonReader.nextString());
                    break;
                case "reasonCode":
                    ir2Var.g(jsonReader.nextInt());
                    break;
                case "traceFile":
                    ir2Var.j(jsonReader.nextString());
                    break;
                case "importance":
                    ir2Var.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return ir2Var.a();
    }

    public static List b(JsonReader jsonReader, fr6 fr6Var) {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(fr6Var.a(jsonReader));
        }
        jsonReader.endArray();
        return Collections.unmodifiableList(arrayList);
    }

    public static mr2 c(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        String strNextString = null;
        String strNextString2 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals(Action.KEY_ATTRIBUTE)) {
                strNextString = jsonReader.nextString();
                if (strNextString == null) {
                    k530.j("Null key");
                    return null;
                }
            } else if (strNextName.equals("value")) {
                strNextString2 = jsonReader.nextString();
                if (strNextString2 == null) {
                    k530.j("Null value");
                    return null;
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (strNextString != null && strNextString2 != null) {
            return new mr2(strNextString, strNextString2);
        }
        StringBuilder sb = new StringBuilder();
        if (strNextString == null) {
            sb.append(" key");
        }
        if (strNextString2 == null) {
            sb.append(" value");
        }
        k530.f(rr4.o("Missing required properties:", sb));
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:111:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:146:0x022d  */
    /* JADX WARN: Code duplicated, block: B:236:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r22v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r22v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r22v4 */
    /* JADX WARN: Type inference failed for: r22v5 */
    /* JADX WARN: Type inference failed for: r23v1, types: [bs2] */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r23v5 */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX WARN: Type inference failed for: r23v7 */
    /* JADX WARN: Type inference failed for: r23v8 */
    /* JADX WARN: Type inference failed for: r23v9 */
    /* JADX WARN: Type inference failed for: r24v1, types: [fq6] */
    /* JADX WARN: Type inference failed for: r24v2, types: [jr2] */
    /* JADX WARN: Type inference failed for: r24v3 */
    /* JADX WARN: Type inference failed for: r24v4 */
    /* JADX WARN: Type inference failed for: r24v5 */
    /* JADX WARN: Type inference failed for: r25v1, types: [cs2] */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r26v4 */
    /* JADX WARN: Type inference failed for: r26v5 */
    /* JADX WARN: Type inference failed for: r26v6 */
    /* JADX WARN: Type inference failed for: r26v7 */
    /* JADX WARN: Type inference failed for: r26v8 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    public static xr2 d(JsonReader jsonReader) throws IOException {
        byte b;
        xr2 xr2Var;
        xr2 xr2Var2;
        wr2 wr2Var = new wr2();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            boolean z = false;
            switch (strNextName) {
                case "device":
                    b = 0;
                    break;
                case "rollouts":
                    b = 1;
                    break;
                case "app":
                    b = 2;
                    break;
                case "log":
                    b = 3;
                    break;
                case "type":
                    b = 4;
                    break;
                case "timestamp":
                    b = 5;
                    break;
                default:
                    b = -1;
                    break;
            }
            byte b2 = 6;
            xr2 xr2Var3 = null;
            switch (b) {
                case 0:
                    is2 is2Var = new is2();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.getClass();
                        switch (strNextName2) {
                            case "batteryLevel":
                                is2Var.a = Double.valueOf(jsonReader.nextDouble());
                                break;
                            case "batteryVelocity":
                                is2Var.b = jsonReader.nextInt();
                                is2Var.g = (byte) (is2Var.g | 1);
                                break;
                            case "orientation":
                                is2Var.d = jsonReader.nextInt();
                                is2Var.g = (byte) (is2Var.g | 4);
                                break;
                            case "diskUsed":
                                is2Var.f = jsonReader.nextLong();
                                is2Var.g = (byte) (is2Var.g | 16);
                                break;
                            case "ramUsed":
                                is2Var.e = jsonReader.nextLong();
                                is2Var.g = (byte) (is2Var.g | 8);
                                break;
                            case "proximityOn":
                                is2Var.c = jsonReader.nextBoolean();
                                is2Var.g = (byte) (is2Var.g | 2);
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    wr2Var.d = is2Var.a();
                    break;
                case 1:
                    xi50 xi50Var = new xi50(b2, z);
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName3 = jsonReader.nextName();
                        strNextName3.getClass();
                        if (strNextName3.equals("assignments")) {
                            xi50Var.F(b(jsonReader, new oa6((byte) 14)));
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    wr2Var.f = xi50Var.g();
                    break;
                case 2:
                    jsonReader.beginObject();
                    boolean z2 = false;
                    int iNextInt = 0;
                    zr2 zr2Var = null;
                    List listUnmodifiableList = null;
                    List listUnmodifiableList2 = null;
                    Boolean boolValueOf = null;
                    hs2 hs2VarG = null;
                    List listUnmodifiableList3 = null;
                    while (jsonReader.hasNext()) {
                        String strNextName4 = jsonReader.nextName();
                        strNextName4.getClass();
                        switch (strNextName4) {
                            case "appProcessDetails":
                                xr2Var = xr2Var3;
                                ArrayList arrayList = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList.add(g(jsonReader));
                                }
                                jsonReader.endArray();
                                listUnmodifiableList3 = Collections.unmodifiableList(arrayList);
                                xr2Var3 = xr2Var;
                                break;
                            case "background":
                                xr2Var = xr2Var3;
                                boolValueOf = Boolean.valueOf(jsonReader.nextBoolean());
                                xr2Var3 = xr2Var;
                                break;
                            case "execution":
                                jsonReader.beginObject();
                                xr2 xr2Var4 = xr2Var3;
                                xr2 xr2Var5 = xr2Var4;
                                xr2 xr2Var6 = xr2Var5;
                                xr2 xr2Var7 = xr2Var6;
                                ?? r26 = xr2Var7;
                                ?? B = xr2Var4;
                                ?? E = xr2Var5;
                                ?? A = xr2Var6;
                                ?? cs2Var = xr2Var7;
                                while (jsonReader.hasNext()) {
                                    String strNextName5 = jsonReader.nextName();
                                    strNextName5.getClass();
                                    switch (strNextName5) {
                                        case "appExitInfo":
                                            xr2Var2 = xr2Var3;
                                            A = a(jsonReader);
                                            xr2Var3 = xr2Var2;
                                            B = B;
                                            E = E;
                                            A = A;
                                            cs2Var = cs2Var;
                                            r26 = r26;
                                            break;
                                        case "threads":
                                            xr2Var2 = xr2Var3;
                                            B = b(jsonReader, new wg3((byte) 26));
                                            xr2Var3 = xr2Var2;
                                            B = B;
                                            E = E;
                                            A = A;
                                            cs2Var = cs2Var;
                                            r26 = r26;
                                            break;
                                        case "signal":
                                            jsonReader.beginObject();
                                            long jNextLong = 0;
                                            byte b3 = 0;
                                            xr2 xr2Var8 = xr2Var3;
                                            ?? NextString = xr2Var8;
                                            ?? NextString2 = xr2Var8;
                                            while (jsonReader.hasNext()) {
                                                String strNextName6 = jsonReader.nextName();
                                                strNextName6.getClass();
                                                xr2 xr2Var9 = xr2Var3;
                                                switch (strNextName6) {
                                                    case "address":
                                                        b3 = (byte) (b3 | 1);
                                                        jNextLong = jsonReader.nextLong();
                                                        break;
                                                    case "code":
                                                        NextString = jsonReader.nextString();
                                                        if (NextString == 0) {
                                                            k530.j("Null code");
                                                            return xr2Var9;
                                                        }
                                                        break;
                                                        break;
                                                    case "name":
                                                        NextString2 = jsonReader.nextString();
                                                        if (NextString2 == 0) {
                                                            k530.j("Null name");
                                                            return xr2Var9;
                                                        }
                                                        break;
                                                        break;
                                                    default:
                                                        jsonReader.skipValue();
                                                        break;
                                                }
                                                xr2Var3 = xr2Var9;
                                                NextString2 = NextString2;
                                                NextString = NextString;
                                            }
                                            xr2Var2 = xr2Var3;
                                            jsonReader.endObject();
                                            if (b3 == 1 && NextString2 != 0 && NextString != 0) {
                                                cs2Var = new cs2(NextString2, NextString, jNextLong);
                                                xr2Var3 = xr2Var2;
                                                B = B;
                                                E = E;
                                                A = A;
                                                cs2Var = cs2Var;
                                                r26 = r26;
                                                break;
                                            } else {
                                                StringBuilder sb = new StringBuilder();
                                                if (NextString2 == 0) {
                                                    sb.append(" name");
                                                }
                                                if (NextString == 0) {
                                                    sb.append(" code");
                                                }
                                                if ((b3 & 1) == 0) {
                                                    sb.append(" address");
                                                }
                                                k530.f(rr4.o("Missing required properties:", sb));
                                                return xr2Var2;
                                            }
                                            break;
                                        case "binaries":
                                            List listB = b(jsonReader, new wg3((byte) 27));
                                            E = E;
                                            r26 = listB;
                                            if (listB == null) {
                                                k530.j("Null binaries");
                                                return xr2Var3;
                                            }
                                            xr2Var2 = xr2Var3;
                                            xr2Var3 = xr2Var2;
                                            B = B;
                                            E = E;
                                            A = A;
                                            cs2Var = cs2Var;
                                            r26 = r26;
                                            break;
                                        case "exception":
                                            E = e(jsonReader);
                                            r26 = r26;
                                            xr2Var2 = xr2Var3;
                                            xr2Var3 = xr2Var2;
                                            B = B;
                                            E = E;
                                            A = A;
                                            cs2Var = cs2Var;
                                            r26 = r26;
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            E = E;
                                            r26 = r26;
                                            xr2Var2 = xr2Var3;
                                            xr2Var3 = xr2Var2;
                                            B = B;
                                            E = E;
                                            A = A;
                                            cs2Var = cs2Var;
                                            r26 = r26;
                                            break;
                                    }
                                }
                                xr2Var = xr2Var3;
                                jsonReader.endObject();
                                if (cs2Var != 0 && r26 != 0) {
                                    zr2Var = new zr2(B, E, A, cs2Var, r26);
                                    xr2Var3 = xr2Var;
                                    break;
                                } else {
                                    StringBuilder sb2 = new StringBuilder();
                                    if (cs2Var == 0) {
                                        sb2.append(" signal");
                                    }
                                    if (r26 == 0) {
                                        sb2.append(" binaries");
                                    }
                                    k530.f(rr4.o("Missing required properties:", sb2));
                                    return xr2Var;
                                }
                                break;
                            case "internalKeys":
                                ArrayList arrayList2 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList2.add(c(jsonReader));
                                }
                                jsonReader.endArray();
                                listUnmodifiableList2 = Collections.unmodifiableList(arrayList2);
                                xr2Var = xr2Var3;
                                xr2Var3 = xr2Var;
                                break;
                            case "customAttributes":
                                ArrayList arrayList3 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList3.add(c(jsonReader));
                                }
                                jsonReader.endArray();
                                listUnmodifiableList = Collections.unmodifiableList(arrayList3);
                                xr2Var = xr2Var3;
                                xr2Var3 = xr2Var;
                                break;
                            case "uiOrientation":
                                iNextInt = jsonReader.nextInt();
                                z2 = true;
                                xr2Var = xr2Var3;
                                xr2Var3 = xr2Var;
                                break;
                            case "currentProcessDetails":
                                hs2VarG = g(jsonReader);
                                xr2Var = xr2Var3;
                                xr2Var3 = xr2Var;
                                break;
                            default:
                                jsonReader.skipValue();
                                xr2Var = xr2Var3;
                                xr2Var3 = xr2Var;
                                break;
                        }
                    }
                    xr2 xr2Var10 = xr2Var3;
                    jsonReader.endObject();
                    if (!z2 || zr2Var == null) {
                        StringBuilder sb3 = new StringBuilder();
                        if (zr2Var == null) {
                            sb3.append(" execution");
                        }
                        if (!z2) {
                            sb3.append(" uiOrientation");
                        }
                        k530.f(rr4.o("Missing required properties:", sb3));
                        return xr2Var10;
                    }
                    wr2Var.c = new yr2(zr2Var, listUnmodifiableList, listUnmodifiableList2, boolValueOf, hs2VarG, listUnmodifiableList3, iNextInt);
                    break;
                case 3:
                    jsonReader.beginObject();
                    String strNextString = null;
                    while (jsonReader.hasNext()) {
                        if (jsonReader.nextName().equals("content")) {
                            strNextString = jsonReader.nextString();
                            if (strNextString == null) {
                                k530.j("Null content");
                                return null;
                            }
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    if (strNextString == null) {
                        k530.f("Missing required properties: content");
                        return null;
                    }
                    wr2Var.e = new ks2(strNextString);
                    break;
                    break;
                case 4:
                    String strNextString2 = jsonReader.nextString();
                    if (strNextString2 == null) {
                        k530.j("Null type");
                        return null;
                    }
                    wr2Var.b = strNextString2;
                    break;
                    break;
                case 5:
                    wr2Var.a = jsonReader.nextLong();
                    wr2Var.g = (byte) (wr2Var.g | 1);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return wr2Var.a();
    }

    public static bs2 e(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        byte b = 0;
        int iNextInt = 0;
        String strNextString = null;
        String strNextString2 = null;
        List listB = null;
        bs2 bs2VarE = null;
        while (true) {
            if (!jsonReader.hasNext()) {
                jsonReader.endObject();
                if (b == 1 && strNextString != null && listB != null) {
                    return new bs2(strNextString, strNextString2, listB, bs2VarE, iNextInt);
                }
                StringBuilder sb = new StringBuilder();
                if (strNextString == null) {
                    sb.append(" type");
                }
                if (listB == null) {
                    sb.append(" frames");
                }
                if ((b & 1) == 0) {
                    sb.append(" overflowCount");
                }
                k530.f(rr4.o("Missing required properties:", sb));
                return null;
            }
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    listB = b(jsonReader, new wg3((byte) 28));
                    if (listB == null) {
                        k530.j("Null frames");
                        return null;
                    }
                    break;
                    break;
                case "reason":
                    strNextString2 = jsonReader.nextString();
                    break;
                case "type":
                    strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        k530.j("Null type");
                        return null;
                    }
                    break;
                    break;
                case "causedBy":
                    bs2VarE = e(jsonReader);
                    break;
                case "overflowCount":
                    iNextInt = jsonReader.nextInt();
                    b = (byte) (b | 1);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
    }

    public static fs2 f(JsonReader jsonReader) throws IOException {
        es2 es2Var = new es2();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "offset":
                    es2Var.d = jsonReader.nextLong();
                    es2Var.f = (byte) (es2Var.f | 2);
                    break;
                case "symbol":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        k530.j("Null symbol");
                        return null;
                    }
                    es2Var.b = strNextString;
                    break;
                    break;
                case "pc":
                    es2Var.a = jsonReader.nextLong();
                    es2Var.f = (byte) (es2Var.f | 1);
                    break;
                case "file":
                    es2Var.c = jsonReader.nextString();
                    break;
                case "importance":
                    es2Var.e = jsonReader.nextInt();
                    es2Var.f = (byte) (es2Var.f | 4);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return es2Var.a();
    }

    public static hs2 g(JsonReader jsonReader) throws IOException {
        gs2 gs2Var = new gs2();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "pid":
                    gs2Var.b = jsonReader.nextInt();
                    gs2Var.e = (byte) (gs2Var.e | 1);
                    break;
                case "processName":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        k530.j("Null processName");
                        return null;
                    }
                    gs2Var.a = strNextString;
                    break;
                    break;
                case "defaultProcess":
                    gs2Var.d = jsonReader.nextBoolean();
                    gs2Var.e = (byte) (gs2Var.e | 4);
                    break;
                case "importance":
                    gs2Var.c = jsonReader.nextInt();
                    gs2Var.e = (byte) (gs2Var.e | 2);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return gs2Var.a();
    }

    /* JADX WARN: Code duplicated, block: B:170:0x0256  */
    public static gr2 h(JsonReader jsonReader) throws IOException {
        byte b;
        Charset charset = dr6.a;
        fr2 fr2Var = new fr2();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "ndkPayload":
                    nr2 nr2Var = new nr2((byte) 0);
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.getClass();
                        if (strNextName2.equals("files")) {
                            nr2Var.c(b(jsonReader, new oa6(HttpConstants.CR)));
                        } else if (strNextName2.equals("orgId")) {
                            nr2Var.d(jsonReader.nextString());
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    fr2Var.k = nr2Var.a();
                    continue;
                    break;
                case "sdkVersion":
                    String strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        k530.j("Null sdkVersion");
                        return null;
                    }
                    fr2Var.a = strNextString;
                    break;
                    break;
                case "appQualitySessionId":
                    fr2Var.g = jsonReader.nextString();
                    break;
                case "appExitInfo":
                    fr2Var.l = a(jsonReader);
                    break;
                case "buildVersion":
                    String strNextString2 = jsonReader.nextString();
                    if (strNextString2 == null) {
                        k530.j("Null buildVersion");
                        return null;
                    }
                    fr2Var.h = strNextString2;
                    break;
                    break;
                case "firebaseAuthenticationToken":
                    fr2Var.f = jsonReader.nextString();
                    break;
                case "gmpAppId":
                    String strNextString3 = jsonReader.nextString();
                    if (strNextString3 == null) {
                        k530.j("Null gmpAppId");
                        return null;
                    }
                    fr2Var.b = strNextString3;
                    break;
                    break;
                case "installationUuid":
                    String strNextString4 = jsonReader.nextString();
                    if (strNextString4 == null) {
                        k530.j("Null installationUuid");
                        return null;
                    }
                    fr2Var.d = strNextString4;
                    break;
                    break;
                case "firebaseInstallationId":
                    fr2Var.e = jsonReader.nextString();
                    break;
                case "platform":
                    fr2Var.c = jsonReader.nextInt();
                    fr2Var.m = (byte) (fr2Var.m | 1);
                    break;
                case "displayVersion":
                    String strNextString5 = jsonReader.nextString();
                    if (strNextString5 == null) {
                        k530.j("Null displayVersion");
                        return null;
                    }
                    fr2Var.i = strNextString5;
                    break;
                    break;
                case "session":
                    qr2 qr2Var = new qr2();
                    qr2Var.f = false;
                    qr2Var.m = (byte) (qr2Var.m | 2);
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName3 = jsonReader.nextName();
                        strNextName3.getClass();
                        switch (strNextName3) {
                            case "startedAt":
                                qr2Var.d = jsonReader.nextLong();
                                qr2Var.m = (byte) (qr2Var.m | 1);
                                break;
                            case "appQualitySessionId":
                                qr2Var.c = jsonReader.nextString();
                                break;
                            case "identifier":
                                qr2Var.b = new String(Base64.decode(jsonReader.nextString(), 2), dr6.a);
                                break;
                            case "endedAt":
                                qr2Var.e = Long.valueOf(jsonReader.nextLong());
                                break;
                            case "device":
                                ur2 ur2Var = new ur2();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String strNextName4 = jsonReader.nextName();
                                    strNextName4.getClass();
                                    switch (strNextName4) {
                                        case "simulator":
                                            ur2Var.f = jsonReader.nextBoolean();
                                            ur2Var.j = (byte) (ur2Var.j | 16);
                                            break;
                                        case "manufacturer":
                                            String strNextString6 = jsonReader.nextString();
                                            if (strNextString6 == null) {
                                                k530.j("Null manufacturer");
                                                return null;
                                            }
                                            ur2Var.h = strNextString6;
                                            break;
                                            break;
                                        case "ram":
                                            ur2Var.d = jsonReader.nextLong();
                                            ur2Var.j = (byte) (ur2Var.j | 4);
                                            break;
                                        case "arch":
                                            ur2Var.a = jsonReader.nextInt();
                                            ur2Var.j = (byte) (ur2Var.j | 1);
                                            break;
                                        case "diskSpace":
                                            ur2Var.e = jsonReader.nextLong();
                                            ur2Var.j = (byte) (ur2Var.j | 8);
                                            break;
                                        case "cores":
                                            ur2Var.c = jsonReader.nextInt();
                                            ur2Var.j = (byte) (ur2Var.j | 2);
                                            break;
                                        case "model":
                                            String strNextString7 = jsonReader.nextString();
                                            if (strNextString7 == null) {
                                                k530.j("Null model");
                                                return null;
                                            }
                                            ur2Var.b = strNextString7;
                                            break;
                                            break;
                                        case "state":
                                            ur2Var.g = jsonReader.nextInt();
                                            ur2Var.j = (byte) (ur2Var.j | HttpConstants.SP);
                                            break;
                                        case "modelClass":
                                            String strNextString8 = jsonReader.nextString();
                                            if (strNextString8 == null) {
                                                k530.j("Null modelClass");
                                                return null;
                                            }
                                            ur2Var.i = strNextString8;
                                            break;
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                qr2Var.j = ur2Var.a();
                                break;
                            case "events":
                                ArrayList arrayList = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList.add(d(jsonReader));
                                }
                                jsonReader.endArray();
                                qr2Var.k = Collections.unmodifiableList(arrayList);
                                break;
                            case "os":
                                ps2 ps2Var = new ps2();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String strNextName5 = jsonReader.nextName();
                                    strNextName5.getClass();
                                    switch (strNextName5) {
                                        case "buildVersion":
                                            String strNextString9 = jsonReader.nextString();
                                            if (strNextString9 == null) {
                                                k530.j("Null buildVersion");
                                                return null;
                                            }
                                            ps2Var.c = strNextString9;
                                            break;
                                            break;
                                        case "jailbroken":
                                            ps2Var.d = jsonReader.nextBoolean();
                                            ps2Var.e = (byte) (ps2Var.e | 2);
                                            break;
                                        case "version":
                                            String strNextString10 = jsonReader.nextString();
                                            if (strNextString10 == null) {
                                                k530.j("Null version");
                                                return null;
                                            }
                                            ps2Var.b = strNextString10;
                                            break;
                                            break;
                                        case "platform":
                                            ps2Var.a = jsonReader.nextInt();
                                            ps2Var.e = (byte) (ps2Var.e | 1);
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                qr2Var.i = ps2Var.a();
                                break;
                            case "app":
                                jsonReader.beginObject();
                                String strNextString11 = null;
                                String strNextString12 = null;
                                String strNextString13 = null;
                                String strNextString14 = null;
                                String strNextString15 = null;
                                String strNextString16 = null;
                                while (jsonReader.hasNext()) {
                                    String strNextName6 = jsonReader.nextName();
                                    strNextName6.getClass();
                                    switch (strNextName6.hashCode()) {
                                        case -1618432855:
                                            if (!strNextName6.equals("identifier")) {
                                                b = -1;
                                            } else {
                                                b = 0;
                                            }
                                            break;
                                        case -519438642:
                                            if (!strNextName6.equals("developmentPlatform")) {
                                                b = -1;
                                            } else {
                                                b = 1;
                                            }
                                            break;
                                        case 213652010:
                                            if (!strNextName6.equals("developmentPlatformVersion")) {
                                                b = -1;
                                            } else {
                                                b = 2;
                                            }
                                            break;
                                        case 351608024:
                                            b = !strNextName6.equals("version") ? (byte) -1 : (byte) 3;
                                            break;
                                        case 719853845:
                                            b = !strNextName6.equals("installationUuid") ? (byte) -1 : (byte) 4;
                                            break;
                                        case 1975623094:
                                            b = !strNextName6.equals("displayVersion") ? (byte) -1 : (byte) 5;
                                            break;
                                        default:
                                            b = -1;
                                            break;
                                    }
                                    switch (b) {
                                        case 0:
                                            strNextString16 = jsonReader.nextString();
                                            if (strNextString16 == null) {
                                                k530.j("Null identifier");
                                                return null;
                                            }
                                            break;
                                            break;
                                        case 1:
                                            strNextString14 = jsonReader.nextString();
                                            break;
                                        case 2:
                                            strNextString15 = jsonReader.nextString();
                                            break;
                                        case 3:
                                            strNextString11 = jsonReader.nextString();
                                            if (strNextString11 == null) {
                                                k530.j("Null version");
                                                return null;
                                            }
                                            break;
                                            break;
                                        case 4:
                                            strNextString13 = jsonReader.nextString();
                                            break;
                                        case 5:
                                            strNextString12 = jsonReader.nextString();
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                if (strNextString16 != null && strNextString11 != null) {
                                    qr2Var.g = new sr2(strNextString16, strNextString11, strNextString12, strNextString13, strNextString14, strNextString15);
                                    break;
                                } else {
                                    StringBuilder sb = new StringBuilder();
                                    if (strNextString16 == null) {
                                        sb.append(" identifier");
                                    }
                                    if (strNextString11 == null) {
                                        sb.append(" version");
                                    }
                                    k530.f(rr4.o("Missing required properties:", sb));
                                    return null;
                                }
                                break;
                            case "user":
                                jsonReader.beginObject();
                                String strNextString17 = null;
                                while (jsonReader.hasNext()) {
                                    if (jsonReader.nextName().equals("identifier")) {
                                        strNextString17 = jsonReader.nextString();
                                        if (strNextString17 == null) {
                                            k530.j("Null identifier");
                                            return null;
                                        }
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                                if (strNextString17 == null) {
                                    k530.f("Missing required properties: identifier");
                                    return null;
                                }
                                qr2Var.h = new rs2(strNextString17);
                                break;
                                break;
                            case "generator":
                                String strNextString18 = jsonReader.nextString();
                                if (strNextString18 == null) {
                                    k530.j("Null generator");
                                    return null;
                                }
                                qr2Var.a = strNextString18;
                                break;
                                break;
                            case "crashed":
                                qr2Var.f = jsonReader.nextBoolean();
                                qr2Var.m = (byte) (qr2Var.m | 2);
                                break;
                            case "generatorType":
                                qr2Var.l = jsonReader.nextInt();
                                qr2Var.m = (byte) (qr2Var.m | 4);
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    fr2Var.j = qr2Var.a();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return fr2Var.a();
    }

    public static gr2 i(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                gr2 gr2VarH = h(jsonReader);
                jsonReader.close();
                return gr2VarH;
            } catch (Throwable th) {
                try {
                    jsonReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }
}
