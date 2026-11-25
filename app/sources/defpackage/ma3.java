package defpackage;

import android.text.SpannableStringBuilder;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ma3 {
    public static final String b;
    public static final String c;
    public static final ma3 d;
    public static final ma3 e;
    public final boolean a;

    static {
        gj gjVar = zjy.c;
        b = Character.toString((char) 8206);
        c = Character.toString((char) 8207);
        d = new ma3(false);
        e = new ma3(true);
    }

    public ma3(boolean z) {
        gj gjVar = zjy.a;
        this.a = z;
    }

    public static int a(CharSequence charSequence) {
        byte directionality;
        la3 la3Var = new la3(charSequence);
        la3Var.c = 0;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = la3Var.c;
            if (i4 < la3Var.b && i == 0) {
                CharSequence charSequence2 = la3Var.a;
                char cCharAt = charSequence2.charAt(i4);
                la3Var.d = cCharAt;
                boolean zIsHighSurrogate = Character.isHighSurrogate(cCharAt);
                int i5 = la3Var.c;
                if (zIsHighSurrogate) {
                    int iCodePointAt = Character.codePointAt(charSequence2, i5);
                    la3Var.c = Character.charCount(iCodePointAt) + la3Var.c;
                    directionality = Character.getDirectionality(iCodePointAt);
                } else {
                    la3Var.c = i5 + 1;
                    char c2 = la3Var.d;
                    directionality = c2 < 1792 ? la3.e[c2] : Character.getDirectionality(c2);
                }
                if (directionality != 0) {
                    if (directionality == 1 || directionality == 2) {
                        if (i3 == 0) {
                            return 1;
                        }
                    } else if (directionality != 9) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                i3++;
                                i2 = -1;
                                continue;
                            case 16:
                            case 17:
                                i3++;
                                i2 = 1;
                                continue;
                            case 18:
                                i3--;
                                i2 = 0;
                                continue;
                        }
                    }
                } else if (i3 == 0) {
                    return -1;
                }
                i = i3;
            }
        }
        if (i != 0) {
            if (i2 == 0) {
                while (la3Var.c > 0) {
                    switch (la3Var.a()) {
                        case 14:
                        case 15:
                            if (i == i3) {
                                return -1;
                            }
                            i3--;
                            break;
                        case 16:
                        case 17:
                            if (i == i3) {
                                return 1;
                            }
                            i3--;
                            break;
                        case 18:
                            i3++;
                            break;
                        default:
                            break;
                    }
                }
            } else {
                return i2;
            }
        }
        return 0;
    }

    public static int b(CharSequence charSequence) {
        la3 la3Var = new la3(charSequence);
        la3Var.c = la3Var.b;
        int i = 0;
        while (true) {
            int i2 = i;
            while (la3Var.c > 0) {
                byte bA = la3Var.a();
                if (bA == 0) {
                    if (i == 0) {
                        return -1;
                    }
                    if (i2 == 0) {
                    }
                } else if (bA == 1 || bA == 2) {
                    if (i == 0) {
                        return 1;
                    }
                    if (i2 == 0) {
                    }
                } else if (bA != 9) {
                    switch (bA) {
                        case 14:
                        case 15:
                            if (i2 == i) {
                                return -1;
                            }
                            i--;
                            break;
                        case 16:
                        case 17:
                            if (i2 == i) {
                                return 1;
                            }
                            i--;
                            break;
                        case 18:
                            i++;
                            break;
                        default:
                            if (i2 != 0) {
                            }
                            break;
                    }
                } else {
                    continue;
                }
            }
            return 0;
        }
    }

    public final SpannableStringBuilder c(CharSequence charSequence) {
        String str;
        gj gjVar = zjy.c;
        if (charSequence == null) {
            return null;
        }
        boolean zD = gjVar.d(charSequence.length(), charSequence);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean zD2 = (zD ? zjy.b : zjy.a).d(charSequence.length(), charSequence);
        String str2 = "";
        String str3 = c;
        String str4 = b;
        boolean z = this.a;
        if (z || !(zD2 || a(charSequence) == 1)) {
            str = (!z || (zD2 && a(charSequence) != -1)) ? "" : str3;
        } else {
            str = str4;
        }
        spannableStringBuilder.append((CharSequence) str);
        if (zD != z) {
            spannableStringBuilder.append(zD ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        boolean zD3 = (zD ? zjy.b : zjy.a).d(charSequence.length(), charSequence);
        if (!z && (zD3 || b(charSequence) == 1)) {
            str2 = str4;
        } else if (z && (!zD3 || b(charSequence) == -1)) {
            str2 = str3;
        }
        spannableStringBuilder.append((CharSequence) str2);
        return spannableStringBuilder;
    }
}
