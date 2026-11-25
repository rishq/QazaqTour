package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Base64;
import android.view.MenuItem;
import coil.memory.MemoryCache$Key;
import com.alltrails.custom.route.details.ui.CustomRouteDetailsActivity;
import com.alltrails.custom.route.details.ui.model.CustomRouteDetailsArgs;
import com.google.zxing.WriterException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import kotlin.Pair;
import kotlin.text.StringsKt;
import kotlin.text.b;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sx5 implements vij, n0e, uv20, e710, er4, m3w, bzk, gb30 {
    public static byte[] h(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            bArr3[i] = bArr[i];
        }
        int length2 = bArr2.length;
        for (int i2 = 0; i2 < length2; i2++) {
            bArr3[bArr.length + i2] = bArr2[i2];
        }
        return bArr3;
    }

    public static byte[] i(Cipher cipher, byte[] bArr) throws BadPaddingException, IllegalBlockSizeException {
        byte[] bArrH = new byte[0];
        byte[] bArr2 = new byte[bArr.length > 245 ? 245 : bArr.length];
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            if (i > 0 && i % 245 == 0) {
                byte[] bArrDoFinal = cipher.doFinal(bArr2);
                bArrDoFinal.getClass();
                bArrH = h(bArrH, bArrDoFinal);
                bArr2 = new byte[i + 245 > bArr.length ? bArr.length - i : 245];
            }
            bArr2[i % 245] = bArr[i];
        }
        byte[] bArrDoFinal2 = cipher.doFinal(bArr2);
        bArrDoFinal2.getClass();
        return h(bArrH, bArrDoFinal2);
    }

    public static String l(PublicKey publicKey, String str) {
        try {
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(1, publicKey);
            Charset charsetForName = Charset.forName("UTF-8");
            charsetForName.getClass();
            byte[] bytes = str.getBytes(charsetForName);
            bytes.getClass();
            return "" + Base64.encodeToString(i(cipher, bytes), 0);
        } catch (IOException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException unused) {
            return "";
        }
    }

    public static Map o(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((e120) obj).c == x120.Trail) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList) {
            v30 v30Var = new v30(((e120) obj2).a);
            Object arrayList2 = linkedHashMap.get(v30Var);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(v30Var, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        ArrayList arrayList3 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Iterable iterable = (Iterable) entry.getValue();
            ArrayList arrayList4 = new ArrayList(jz4.q(10, iterable));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList4.add(new l220(((e120) it.next()).d));
            }
            arrayList3.add(new Pair(key, arrayList4));
        }
        return sjk.l(arrayList3);
    }

    public static Long p(bah bahVar, String str) {
        Object obj = bahVar.get(str);
        hah hahVar = obj instanceof hah ? (hah) obj : null;
        if (hahVar != null) {
            cmg cmgVar = l9h.a;
            Double dF = b.f(hahVar.k());
            if (dF != null) {
                return Long.valueOf((long) dF.doubleValue());
            }
        }
        return null;
    }

    public static Intent q(Context context, Long l, Long l2, qd0 qd0Var, v77 v77Var) {
        context.getClass();
        qd0Var.getClass();
        v77Var.getClass();
        Intent intent = new Intent(context, (Class<?>) CustomRouteDetailsActivity.class);
        intent.putExtra("custom_route_details_args_key", new CustomRouteDetailsArgs(l != null ? l.longValue() : 0L, l2 != null ? l2.longValue() : 0L, qd0Var, v77Var));
        return intent;
    }

    public static String s(bah bahVar, String str) {
        Object obj = bahVar.get(str);
        hah hahVar = obj instanceof hah ? (hah) obj : null;
        if (hahVar != null) {
            cmg cmgVar = l9h.a;
            String strK = hahVar instanceof y9h ? null : hahVar.k();
            if (strK != null && !StringsKt.T(strK)) {
                return strK;
            }
        }
        return null;
    }

    @Override // defpackage.er4
    public osg d() {
        osg osgVar = osg.d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis / 1000;
        if ((jCurrentTimeMillis ^ 1000) < 0 && j * 1000 != jCurrentTimeMillis) {
            j--;
        }
        long j2 = jCurrentTimeMillis % 1000;
        int i = (int) ((j2 + (1000 & (((j2 ^ 1000) & ((-j2) | j2)) >> 63))) * 1000000);
        if (j < -31557014167219200L) {
            return osg.d;
        }
        return j > 31556889864403199L ? osg.e : cm60.B(i, j);
    }

    @Override // defpackage.uv20
    public fyk e(MemoryCache$Key memoryCache$Key) {
        return null;
    }

    @Override // defpackage.m3w
    public void f(Uri uri, hi6 hi6Var, Context context, String str) {
        uri.getClass();
        hi6Var.getClass();
        context.getClass();
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(hi6Var.getMimeType());
        intent.putExtra("android.intent.extra.STREAM", uri);
        if (str != null) {
            intent.putExtra("android.intent.extra.TEXT", str);
        }
        intent.addFlags(1);
        intent.setPackage("com.google.android.apps.messaging");
        Intent intent2 = new Intent("android.intent.action.SEND");
        intent2.setType(hi6Var.getMimeType());
        intent2.putExtra("android.intent.extra.STREAM", uri);
        if (str != null) {
            intent2.putExtra("android.intent.extra.TEXT", str);
        }
        intent2.setPackage("com.whatsapp");
        Intent intentCreateChooser = Intent.createChooser(intent, null);
        intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent2});
        context.startActivity(intentCreateChooser);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0087  */
    /* JADX WARN: Code duplicated, block: B:398:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:399:0x00a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0090  */
    /* JADX WARN: Code duplicated, block: B:41:0x0096  */
    /* JADX WARN: Code duplicated, block: B:44:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x009e  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ad A[EDGE_INSN: B:52:0x00ad->B:56:0x00b7 BREAK  A[LOOP:0: B:37:0x008a->B:49:0x00a5]] */
    /* JADX WARN: Code duplicated, block: B:53:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2 A[EDGE_INSN: B:54:0x00b2->B:56:0x00b7 BREAK  A[LOOP:0: B:37:0x008a->B:49:0x00a5]] */
    /* JADX WARN: Code duplicated, block: B:55:0x00b5 A[EDGE_INSN: B:55:0x00b5->B:56:0x00b7 BREAK  A[LOOP:0: B:37:0x008a->B:49:0x00a5]] */
    @Override // defpackage.gb30
    public cc3 k(String str, l13 l13Var, EnumMap enumMap) throws WriterException {
        l6l l6lVar;
        int i;
        int i2;
        jf20 jf20VarA;
        int i3;
        int i4;
        char c;
        int i5;
        wi4 characterSetECIByName;
        int i6;
        boolean z;
        boolean z2;
        char cCharAt;
        int i7;
        int[] iArr = coj.g;
        if (str.isEmpty()) {
            k530.l("Found empty contents");
            return null;
        }
        if (l13Var != l13.QR_CODE) {
            k530.l("Can only encode QR_CODE, but got ".concat(String.valueOf(l13Var)));
            return null;
        }
        kta ktaVarValueOf = kta.L;
        naa naaVar = naa.ERROR_CORRECTION;
        if (enumMap.containsKey(naaVar)) {
            ktaVarValueOf = kta.valueOf(enumMap.get(naaVar).toString());
        }
        naa naaVar2 = naa.MARGIN;
        int i8 = enumMap.containsKey(naaVar2) ? Integer.parseInt(enumMap.get(naaVar2).toString()) : 4;
        naa naaVar3 = naa.CHARACTER_SET;
        boolean zContainsKey = enumMap.containsKey(naaVar3);
        String string = zContainsKey ? enumMap.get(naaVar3).toString() : "ISO-8859-1";
        if (!"Shift_JIS".equals(string)) {
            i6 = 0;
            z = false;
            z2 = false;
            while (true) {
                if (i6 >= str.length()) {
                    if (!z) {
                        if (!z2) {
                            l6lVar = l6l.BYTE;
                            break;
                        }
                        l6lVar = l6l.NUMERIC;
                        break;
                    }
                    l6lVar = l6l.ALPHANUMERIC;
                    break;
                }
                cCharAt = str.charAt(i6);
                if (cCharAt >= '0') {
                    if (cCharAt < '`') {
                        i7 = iArr[cCharAt];
                    } else {
                        i7 = -1;
                    }
                    if (i7 == -1) {
                        l6lVar = l6l.BYTE;
                        break;
                    }
                    z = true;
                } else {
                    if (cCharAt < '`') {
                        i7 = iArr[cCharAt];
                    } else {
                        i7 = -1;
                    }
                    if (i7 == -1) {
                        l6lVar = l6l.BYTE;
                        break;
                    }
                    z = true;
                }
                i6++;
            }
        } else {
            try {
                byte[] bytes = str.getBytes("Shift_JIS");
                int length = bytes.length;
                if (length % 2 != 0) {
                    i6 = 0;
                    z = false;
                    z2 = false;
                    while (true) {
                        if (i6 >= str.length()) {
                            if (!z) {
                                if (!z2) {
                                    l6lVar = l6l.BYTE;
                                    break;
                                }
                                l6lVar = l6l.NUMERIC;
                                break;
                            }
                            l6lVar = l6l.ALPHANUMERIC;
                            break;
                        }
                        cCharAt = str.charAt(i6);
                        if (cCharAt >= '0' || cCharAt > '9') {
                            if (cCharAt < '`') {
                                i7 = iArr[cCharAt];
                            } else {
                                i7 = -1;
                            }
                            if (i7 == -1) {
                                l6lVar = l6l.BYTE;
                                break;
                            }
                            z = true;
                        } else {
                            z2 = true;
                        }
                        i6++;
                    }
                } else {
                    int i9 = 0;
                    while (true) {
                        if (i9 >= length) {
                            l6lVar = l6l.KANJI;
                        } else {
                            int i10 = bytes[i9] & 255;
                            if ((i10 < 129 || i10 > 159) && (i10 < 224 || i10 > 235)) {
                                i6 = 0;
                                z = false;
                                z2 = false;
                                while (true) {
                                    if (i6 >= str.length()) {
                                        if (!z) {
                                            if (!z2) {
                                                l6lVar = l6l.BYTE;
                                                break;
                                            }
                                            l6lVar = l6l.NUMERIC;
                                            break;
                                        }
                                        l6lVar = l6l.ALPHANUMERIC;
                                        break;
                                    }
                                    cCharAt = str.charAt(i6);
                                    if (cCharAt >= '0') {
                                        if (cCharAt < '`') {
                                            i7 = iArr[cCharAt];
                                        } else {
                                            i7 = -1;
                                        }
                                        if (i7 == -1) {
                                            l6lVar = l6l.BYTE;
                                            break;
                                        }
                                        z = true;
                                    } else {
                                        if (cCharAt < '`') {
                                            i7 = iArr[cCharAt];
                                        } else {
                                            i7 = -1;
                                        }
                                        if (i7 == -1) {
                                            l6lVar = l6l.BYTE;
                                            break;
                                        }
                                        z = true;
                                    }
                                    i6++;
                                }
                            } else {
                                i9 += 2;
                            }
                        }
                    }
                }
            } catch (UnsupportedEncodingException unused) {
            }
        }
        ac3 ac3Var = new ac3();
        int i11 = 8;
        if (l6lVar == l6l.BYTE && zContainsKey && (characterSetECIByName = wi4.getCharacterSetECIByName(string)) != null) {
            ac3Var.b(l6l.ECI.getBits(), 4);
            ac3Var.b(characterSetECIByName.getValue(), 8);
        }
        naa naaVar4 = naa.GS1_FORMAT;
        if (enumMap.containsKey(naaVar4) && Boolean.valueOf(enumMap.get(naaVar4).toString()).booleanValue()) {
            i = 4;
            ac3Var.b(l6l.FNC1_FIRST_POSITION.getBits(), 4);
        } else {
            i = 4;
        }
        ac3Var.b(l6lVar.getBits(), i);
        ac3 ac3Var2 = new ac3();
        int i12 = qaa.a[l6lVar.ordinal()];
        char c2 = 2;
        int i13 = 10;
        if (i12 == 1) {
            int length2 = str.length();
            int i14 = 0;
            while (i14 < length2) {
                int iCharAt = str.charAt(i14) - '0';
                int i15 = i14 + 2;
                if (i15 < length2) {
                    ac3Var2.b(((str.charAt(i14 + 1) - '0') * 10) + (iCharAt * 100) + (str.charAt(i15) - '0'), i13);
                    i14 += 3;
                } else {
                    i14++;
                    if (i14 < length2) {
                        ac3Var2.b((iCharAt * 10) + (str.charAt(i14) - '0'), 7);
                        i14 = i15;
                    } else {
                        ac3Var2.b(iCharAt, 4);
                    }
                }
                i13 = 10;
            }
        } else if (i12 == 2) {
            int length3 = str.length();
            int i16 = 0;
            while (i16 < length3) {
                char cCharAt2 = str.charAt(i16);
                int i17 = cCharAt2 < '`' ? iArr[cCharAt2] : -1;
                if (i17 == -1) {
                    throw new WriterException();
                }
                int i18 = i16 + 1;
                if (i18 < length3) {
                    char cCharAt3 = str.charAt(i18);
                    int i19 = cCharAt3 < '`' ? iArr[cCharAt3] : -1;
                    if (i19 == -1) {
                        throw new WriterException();
                    }
                    ac3Var2.b((i17 * 45) + i19, 11);
                    i16 += 2;
                } else {
                    ac3Var2.b(i17, 6);
                    i16 = i18;
                }
            }
        } else if (i12 == 3) {
            try {
                for (byte b : str.getBytes(string)) {
                    ac3Var2.b(b, 8);
                }
            } catch (UnsupportedEncodingException e) {
                throw new WriterException(e);
            }
        } else {
            if (i12 != 4) {
                throw new WriterException("Invalid mode: ".concat(String.valueOf(l6lVar)));
            }
            try {
                byte[] bytes2 = str.getBytes("Shift_JIS");
                int length4 = bytes2.length;
                for (int i20 = 0; i20 < length4; i20 += 2) {
                    int i21 = ((bytes2[i20] & 255) << 8) | (bytes2[i20 + 1] & 255);
                    int i22 = 33088;
                    if (i21 >= 33088 && i21 <= 40956) {
                        i5 = i21 - i22;
                    } else if (i21 < 57408 || i21 > 60351) {
                        i5 = -1;
                    } else {
                        i22 = 49472;
                        i5 = i21 - i22;
                    }
                    if (i5 == -1) {
                        throw new WriterException("Invalid byte sequence");
                    }
                    ac3Var2.b(((i5 >> 8) * 192) + (i5 & 255), 13);
                }
            } catch (UnsupportedEncodingException e2) {
                throw new WriterException(e2);
            }
        }
        naa naaVar5 = naa.QR_VERSION;
        if (enumMap.containsKey(naaVar5)) {
            jf20VarA = jf20.a(Integer.parseInt(enumMap.get(naaVar5).toString()));
            int characterCountBits = l6lVar.getCharacterCountBits(jf20VarA) + ac3Var.c + ac3Var2.c;
            int i23 = jf20VarA.c;
            cn40 cn40Var = jf20VarA.b[ktaVarValueOf.ordinal()];
            byte b2 = cn40Var.b;
            int i24 = 0;
            for (z6i z6iVar : (z6i[]) cn40Var.c) {
                i24 += z6iVar.a;
            }
            if (i23 - (i24 * b2) < (characterCountBits + 7) / 8) {
                throw new WriterException("Data too big for requested version");
            }
            i2 = 8;
        } else {
            int characterCountBits2 = l6lVar.getCharacterCountBits(jf20.a(1)) + ac3Var.c + ac3Var2.c;
            int i25 = 1;
            while (true) {
                if (i25 > 40) {
                    throw new WriterException("Data too big");
                }
                jf20 jf20VarA2 = jf20.a(i25);
                int i26 = jf20VarA2.c;
                cn40 cn40Var2 = jf20VarA2.b[ktaVarValueOf.ordinal()];
                byte b3 = cn40Var2.b;
                char c3 = c2;
                i2 = i11;
                int i27 = 0;
                for (z6i z6iVar2 : (z6i[]) cn40Var2.c) {
                    i27 += z6iVar2.a;
                }
                if (i26 - (i27 * b3) >= (characterCountBits2 + 7) / 8) {
                    int characterCountBits3 = l6lVar.getCharacterCountBits(jf20VarA2) + ac3Var.c + ac3Var2.c;
                    int i28 = 1;
                    while (true) {
                        if (i28 > 40) {
                            throw new WriterException("Data too big");
                        }
                        jf20 jf20VarA3 = jf20.a(i28);
                        int i29 = jf20VarA3.c;
                        cn40 cn40Var3 = jf20VarA3.b[ktaVarValueOf.ordinal()];
                        byte b4 = cn40Var3.b;
                        int i30 = 0;
                        for (z6i z6iVar3 : (z6i[]) cn40Var3.c) {
                            i30 += z6iVar3.a;
                        }
                        if (i29 - (i30 * b4) >= (characterCountBits3 + 7) / 8) {
                            jf20VarA = jf20VarA3;
                            break;
                        }
                        i28++;
                        i2 = 8;
                    }
                } else {
                    i25++;
                    c2 = c3;
                    i11 = 8;
                }
            }
        }
        int i31 = jf20VarA.c;
        ac3 ac3Var3 = new ac3();
        int i32 = ac3Var.c;
        ac3Var3.c(i32);
        for (int i33 = 0; i33 < i32; i33++) {
            ac3Var3.a(ac3Var.d(i33));
        }
        int iE = l6lVar == l6l.BYTE ? ac3Var2.e() : str.length();
        int characterCountBits4 = l6lVar.getCharacterCountBits(jf20VarA);
        int i34 = 1 << characterCountBits4;
        if (iE >= i34) {
            throw new WriterException(iE + " is bigger than " + (i34 - 1));
        }
        ac3Var3.b(iE, characterCountBits4);
        int i35 = ac3Var2.c;
        ac3Var3.c(ac3Var3.c + i35);
        for (int i36 = 0; i36 < i35; i36++) {
            ac3Var3.a(ac3Var2.d(i36));
        }
        cn40 cn40Var4 = jf20VarA.b[ktaVarValueOf.ordinal()];
        byte b5 = cn40Var4.b;
        z6i[] z6iVarArr = (z6i[]) cn40Var4.c;
        int i37 = 0;
        for (z6i z6iVar4 : z6iVarArr) {
            i37 += z6iVar4.a;
        }
        int i38 = i31 - (i37 * b5);
        int i39 = i38 << 3;
        if (ac3Var3.c > i39) {
            throw new WriterException("data bits cannot fit in the QR Code" + ac3Var3.c + " > " + i39);
        }
        for (int i40 = 0; i40 < 4 && ac3Var3.c < i39; i40++) {
            ac3Var3.a(false);
        }
        boolean z3 = false;
        int i41 = ac3Var3.c & 7;
        if (i41 > 0) {
            for (int i42 = i2; i41 < i42; i42 = 8) {
                ac3Var3.a(z3);
                i41++;
                z3 = false;
            }
        }
        int iE2 = i38 - ac3Var3.e();
        for (int i43 = 0; i43 < iE2; i43++) {
            ac3Var3.b((i43 & 1) == 0 ? 236 : 17, 8);
        }
        if (ac3Var3.c != i39) {
            throw new WriterException("Bits size does not equal capacity");
        }
        int i44 = 0;
        for (z6i z6iVar5 : z6iVarArr) {
            i44 += z6iVar5.a;
        }
        if (ac3Var3.e() != i38) {
            throw new WriterException("Number of bits and data bytes does not match");
        }
        ArrayList arrayList = new ArrayList(i44);
        int i45 = 0;
        int i46 = 0;
        int iMax = 0;
        int iMax2 = 0;
        while (i45 < i44) {
            int[] iArr2 = new int[1];
            int[] iArr3 = new int[1];
            if (i45 >= i44) {
                throw new WriterException("Block ID too large");
            }
            int i47 = i31 % i44;
            int i48 = i44 - i47;
            int i49 = i31 / i44;
            int i50 = i38 / i44;
            int i51 = i50 + 1;
            int i52 = i8;
            int i53 = i49 - i50;
            int i54 = (i49 + 1) - i51;
            if (i53 != i54) {
                throw new WriterException("EC bytes mismatch");
            }
            if (i44 != i48 + i47) {
                throw new WriterException("RS blocks mismatch");
            }
            if (i31 != ((i51 + i54) * i47) + ((i50 + i53) * i48)) {
                throw new WriterException("Total bytes mismatch");
            }
            if (i45 < i48) {
                c = 0;
                iArr2[0] = i50;
                iArr3[0] = i53;
            } else {
                c = 0;
                iArr2[0] = i51;
                iArr3[0] = i54;
            }
            int i55 = iArr2[c];
            byte[] bArr = new byte[i55];
            int i56 = i46 << 3;
            int i57 = 0;
            while (i57 < i55) {
                int i58 = i45;
                int i59 = i44;
                int i60 = i57;
                int i61 = i56;
                int i62 = 0;
                for (int i63 = 0; i63 < 8; i63++) {
                    if (ac3Var3.d(i61)) {
                        i62 |= 1 << (7 - i63);
                    }
                    i61++;
                }
                bArr[i60] = (byte) i62;
                i57 = i60 + 1;
                i56 = i61;
                i45 = i58;
                i44 = i59;
            }
            int i64 = i45;
            int i65 = i44;
            int i66 = iArr3[0];
            int[] iArr4 = new int[i55 + i66];
            for (int i67 = 0; i67 < i55; i67++) {
                iArr4[i67] = bArr[i67] & 255;
            }
            new phm(hie.k).B(i66, iArr4);
            byte[] bArr2 = new byte[i66];
            for (int i68 = 0; i68 < i66; i68++) {
                bArr2[i68] = (byte) iArr4[i55 + i68];
            }
            arrayList.add(new ke3(bArr, bArr2));
            iMax = Math.max(iMax, i55);
            iMax2 = Math.max(iMax2, i66);
            i46 += iArr2[0];
            i45 = i64 + 1;
            i44 = i65;
            i8 = i52;
        }
        int i69 = i8;
        if (i38 != i46) {
            throw new WriterException("Data bytes does not match offset");
        }
        ac3 ac3Var4 = new ac3();
        for (int i70 = 0; i70 < iMax; i70++) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                byte[] bArr3 = ((ke3) it.next()).a;
                if (i70 < bArr3.length) {
                    ac3Var4.b(bArr3[i70], 8);
                }
            }
        }
        for (int i71 = 0; i71 < iMax2; i71++) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                byte[] bArr4 = ((ke3) it2.next()).b;
                if (i71 < bArr4.length) {
                    ac3Var4.b(bArr4[i71], 8);
                }
            }
        }
        if (i31 != ac3Var4.e()) {
            StringBuilder sbO = fbu.o(i31, "Interleaving error: ", " and ");
            sbO.append(ac3Var4.e());
            sbO.append(" differ.");
            throw new WriterException(sbO.toString());
        }
        int i72 = (jf20VarA.a * 4) + 17;
        ak3 ak3Var = new ak3(i72, i72);
        int i73 = ak3Var.d;
        int i74 = Integer.MAX_VALUE;
        int i75 = 0;
        int i76 = -1;
        while (true) {
            i3 = ak3Var.c;
            if (i75 >= 8) {
                break;
            }
            eg4.y(ac3Var4, ktaVarValueOf, jf20VarA, i75, ak3Var);
            int iG = p2j.G(ak3Var, false) + p2j.G(ak3Var, true);
            byte[][] bArr5 = (byte[][]) ak3Var.e;
            int i77 = 0;
            int i78 = 0;
            while (i77 < i73 - 1) {
                byte[] bArr6 = bArr5[i77];
                int i79 = i78;
                int i80 = 0;
                while (i80 < i3 - 1) {
                    byte b6 = bArr6[i80];
                    int i81 = i80 + 1;
                    int i82 = i77;
                    if (b6 == bArr6[i81]) {
                        byte[] bArr7 = bArr5[i82 + 1];
                        if (b6 == bArr7[i80] && b6 == bArr7[i81]) {
                            i79++;
                        }
                    }
                    i80 = i81;
                    i77 = i82;
                }
                i77++;
                i78 = i79;
            }
            int i83 = (i78 * 3) + iG;
            int i84 = 0;
            int i85 = 0;
            while (i84 < i73) {
                int i86 = i85;
                int i87 = 0;
                while (i87 < i3) {
                    byte[] bArr8 = bArr5[i84];
                    int i88 = i87 + 6;
                    int i89 = i75;
                    if (i88 < i3) {
                        i4 = i83;
                        byte b7 = 1;
                        if (bArr8[i87] == 1 && bArr8[i87 + 1] == 0 && bArr8[i87 + 2] == 1 && bArr8[i87 + 3] == 1 && bArr8[i87 + 4] == 1 && bArr8[i87 + 5] == 0 && bArr8[i88] == 1) {
                            int iMax3 = Math.max(i87 - 4, 0);
                            int iMin = Math.min(i87, bArr8.length);
                            while (true) {
                                if (iMax3 < iMin) {
                                    int i90 = iMax3;
                                    if (bArr8[i90] == b7) {
                                        int iMax4 = Math.max(i87 + 7, 0);
                                        int iMin2 = Math.min(i87 + 11, bArr8.length);
                                        while (true) {
                                            if (iMax4 < iMin2) {
                                                int i91 = iMax4;
                                                if (bArr8[iMax4] == 1) {
                                                    break;
                                                }
                                                iMax4 = i91 + 1;
                                            }
                                        }
                                    } else {
                                        iMax3 = i90 + 1;
                                        b7 = 1;
                                    }
                                }
                                i86++;
                                break;
                            }
                        }
                    } else {
                        i4 = i83;
                    }
                    int i92 = i84 + 6;
                    if (i92 < i73) {
                        byte b8 = 1;
                        if (bArr5[i84][i87] == 1 && bArr5[i84 + 1][i87] == 0 && bArr5[i84 + 2][i87] == 1 && bArr5[i84 + 3][i87] == 1 && bArr5[i84 + 4][i87] == 1 && bArr5[i84 + 5][i87] == 0 && bArr5[i92][i87] == 1) {
                            int iMax5 = Math.max(i84 - 4, 0);
                            int iMin3 = Math.min(i84, bArr5.length);
                            while (true) {
                                if (iMax5 < iMin3) {
                                    if (bArr5[iMax5][i87] == b8) {
                                        int iMax6 = Math.max(i84 + 7, 0);
                                        int iMin4 = Math.min(i84 + 11, bArr5.length);
                                        while (true) {
                                            if (iMax6 < iMin4) {
                                                if (bArr5[iMax6][i87] == 1) {
                                                    break;
                                                }
                                                iMax6++;
                                            }
                                        }
                                    } else {
                                        iMax5++;
                                        b8 = 1;
                                    }
                                }
                                i86++;
                                break;
                            }
                        }
                    }
                    i87++;
                    i83 = i4;
                    i75 = i89;
                }
                i84++;
                i85 = i86;
            }
            int i93 = i75;
            int i94 = (i85 * 40) + i83;
            int i95 = 0;
            for (int i96 = 0; i96 < i73; i96++) {
                byte[] bArr9 = bArr5[i96];
                for (int i97 = 0; i97 < i3; i97++) {
                    if (bArr9[i97] == 1) {
                        i95++;
                    }
                }
            }
            int i98 = i3 * i73;
            int iAbs = (((Math.abs((i95 << 1) - i98) * 10) / i98) * 10) + i94;
            if (iAbs < i74) {
                i74 = iAbs;
                i76 = i93;
            }
            i75 = i93 + 1;
        }
        eg4.y(ac3Var4, ktaVarValueOf, jf20VarA, i76, ak3Var);
        int i99 = i69 << 1;
        int i100 = i3 + i99;
        int i101 = i99 + i73;
        int iMax7 = Math.max(200, i100);
        int iMax8 = Math.max(200, i101);
        int iMin5 = Math.min(iMax7 / i100, iMax8 / i101);
        int i102 = (iMax7 - (i3 * iMin5)) / 2;
        int i103 = (iMax8 - (i73 * iMin5)) / 2;
        cc3 cc3Var = new cc3(iMax7, iMax8);
        int i104 = 0;
        while (i104 < i73) {
            int i105 = i102;
            int i106 = 0;
            while (i106 < i3) {
                if (ak3Var.p(i106, i104) == 1) {
                    cc3Var.c(i105, i103, iMin5, iMin5);
                }
                i106++;
                i105 += iMin5;
            }
            i104++;
            i103 += iMin5;
        }
        return cc3Var;
    }

    @Override // defpackage.m3w
    public String m() {
        return "com.google.android.apps.messaging";
    }

    @Override // defpackage.bzk
    public boolean n(dzk dzkVar, MenuItem menuItem) {
        return false;
    }

    @Override // defpackage.e710
    public d710 r(ue3 ue3Var, Object obj) {
        qig qigVar = (qig) obj;
        ue3Var.getClass();
        HashSet hashSet = ue3Var.a;
        qigVar.getClass();
        t7n t7nVar = qigVar.b;
        boolean zA = false;
        if (!(t7nVar instanceof d7n) && !(t7nVar instanceof e7n) && !(t7nVar instanceof s7n)) {
            if (t7nVar instanceof j7n) {
                List listA = ((j7n) t7nVar).a();
                ArrayList arrayList = new ArrayList(jz4.q(10, listA));
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((wq10) it.next()).getRemoteId()));
                }
                zA = ue3Var.a(arrayList);
            } else if (t7nVar instanceof k7n) {
                zA = ue3Var.b(((k7n) t7nVar).i.getRemoteId());
            } else if (t7nVar instanceof l7n) {
                mr10 mr10VarF = ((p7n) t7nVar).f();
                if (mr10VarF instanceof lr10) {
                    zA = hashSet.contains(new h0t(((lr10) mr10VarF).b.a));
                }
            } else if (t7nVar instanceof n7n) {
                mr10 mr10VarF2 = ((p7n) t7nVar).f();
                if (mr10VarF2 instanceof lr10) {
                    zA = hashSet.contains(new h0t(((lr10) mr10VarF2).b.a));
                }
            } else {
                if (!(t7nVar instanceof o7n)) {
                    k530.a();
                    return null;
                }
                zA = ue3Var.a(((o7n) t7nVar).j);
            }
        }
        return zA ? b710.a : c710.a;
    }

    @Override // defpackage.vij
    public void g() {
    }

    @Override // defpackage.uv20
    public void b(int i) {
    }

    @Override // defpackage.bzk
    public void j(dzk dzkVar) {
    }

    @Override // defpackage.vij
    public void a(long j, pb2 pb2Var) {
    }

    @Override // defpackage.uv20
    public void c(MemoryCache$Key memoryCache$Key, Bitmap bitmap, Map map, int i) {
    }
}
