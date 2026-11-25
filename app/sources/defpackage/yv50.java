package defpackage;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class yv50 {
    /* JADX WARN: Code duplicated, block: B:100:0x0181 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x0183 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x0185 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x0187  */
    /* JADX WARN: Code duplicated, block: B:105:0x018b  */
    /* JADX WARN: Code duplicated, block: B:106:0x018e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0191  */
    /* JADX WARN: Code duplicated, block: B:108:0x0194  */
    /* JADX WARN: Code duplicated, block: B:109:0x0197  */
    /* JADX WARN: Code duplicated, block: B:110:0x019a  */
    /* JADX WARN: Code duplicated, block: B:51:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:58:0x0113 A[Catch: IllegalAccessException -> 0x0119, NoSuchFieldException -> 0x011b, TryCatch #5 {IllegalAccessException -> 0x0119, NoSuchFieldException -> 0x011b, blocks: (B:56:0x0103, B:58:0x0113, B:60:0x0116), top: B:117:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0124  */
    /* JADX WARN: Code duplicated, block: B:71:0x0129  */
    /* JADX WARN: Code duplicated, block: B:74:0x0131  */
    /* JADX WARN: Code duplicated, block: B:76:0x0138  */
    /* JADX WARN: Code duplicated, block: B:80:0x0146  */
    /* JADX WARN: Code duplicated, block: B:96:0x017a  */
    /* JADX WARN: Code duplicated, block: B:98:0x017d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x017f A[DONT_INVERT] */
    public static final int a(Context context, rc2 rc2Var) {
        rc2 rc2Var2;
        int i;
        char c;
        int i2;
        int i3;
        String str;
        String strZza;
        String[] strArr;
        File file = new File(new File(context.getApplicationInfo().dataDir), "lib");
        if (file.exists()) {
            rc2Var2 = rc2Var;
            i = 1;
            c = 0;
            File[] fileArrListFiles = file.listFiles(new b460(Pattern.compile(".*\\.so$", 2)));
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                rc2Var2.w(5017, 0L, null, null, "No .so");
            } else {
                try {
                    FileInputStream fileInputStream = new FileInputStream(fileArrListFiles[0]);
                    try {
                        byte[] bArr = new byte[20];
                        if (fileInputStream.read(bArr) == 20) {
                            byte[] bArr2 = {0, 0};
                            if (bArr[5] == 2) {
                                b(bArr, null, rc2Var2);
                            } else {
                                bArr2[0] = bArr[19];
                                bArr2[1] = bArr[18];
                                short s = ByteBuffer.wrap(bArr2).getShort();
                                if (s == 3) {
                                    fileInputStream.close();
                                    i2 = 5;
                                } else if (s == 40) {
                                    fileInputStream.close();
                                    i2 = 3;
                                } else if (s == 62) {
                                    fileInputStream.close();
                                    i2 = 7;
                                } else if (s == 183) {
                                    fileInputStream.close();
                                    i2 = 6;
                                } else if (s != 243) {
                                    b(bArr, null, rc2Var2);
                                } else {
                                    fileInputStream.close();
                                    i2 = 8;
                                }
                            }
                        }
                        fileInputStream.close();
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                } catch (IOException e) {
                    b(null, e.toString(), rc2Var2);
                }
                i2 = 1;
            }
            if (i2 == 1000) {
                HashSet hashSet = new HashSet(Arrays.asList("i686", "armv71"));
                strZza = a060.OS_ARCH.zza();
                if (TextUtils.isEmpty(strZza) || !hashSet.contains(strZza)) {
                    try {
                        strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
                        if (strArr != null || strArr.length <= 0) {
                            strZza = Build.CPU_ABI;
                            if (strZza == null) {
                                strZza = Build.CPU_ABI2;
                            }
                        } else {
                            strZza = strArr[c];
                        }
                    } catch (IllegalAccessException e2) {
                        rc2Var2.u(2024, 0L, e2);
                    } catch (NoSuchFieldException e3) {
                        rc2Var2.u(2024, 0L, e3);
                    }
                }
                if (TextUtils.isEmpty(strZza)) {
                    b(null, "Empty dev arch", rc2Var2);
                } else if (!strZza.equalsIgnoreCase("i686") || strZza.equalsIgnoreCase("x86")) {
                    i3 = 5;
                } else if (strZza.equalsIgnoreCase("x86_64")) {
                    i3 = 7;
                } else if (strZza.equalsIgnoreCase("arm64-v8a")) {
                    i3 = 6;
                } else if (strZza.equalsIgnoreCase("armeabi-v7a") || strZza.equalsIgnoreCase("armv71")) {
                    i3 = 3;
                } else if (strZza.equalsIgnoreCase("riscv64")) {
                    i3 = 8;
                } else {
                    b(null, strZza, rc2Var2);
                }
                i3 = i;
            } else {
                i3 = i2;
            }
            if (i3 != i) {
                str = "UNSUPPORTED";
            } else if (i3 != 3) {
                str = "ARM7";
            } else if (i3 != 5) {
                str = "X86";
            } else if (i3 != 6) {
                str = "ARM64";
            } else if (i3 != 7) {
                str = "X86_64";
            } else if (i3 != 8) {
                str = "null";
            } else {
                str = "RISCV64";
            }
            rc2Var2.w(5018, 0L, null, null, str);
            return i3;
        }
        i = 1;
        c = 0;
        rc2Var2 = rc2Var;
        rc2Var2.w(5017, 0L, null, null, "No lib/");
        i2 = 1000;
        if (i2 == 1000) {
            HashSet hashSet2 = new HashSet(Arrays.asList("i686", "armv71"));
            strZza = a060.OS_ARCH.zza();
            if (TextUtils.isEmpty(strZza)) {
                strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
                if (strArr != null) {
                    strZza = Build.CPU_ABI;
                    if (strZza == null) {
                        strZza = Build.CPU_ABI2;
                    }
                } else {
                    strZza = Build.CPU_ABI;
                    if (strZza == null) {
                        strZza = Build.CPU_ABI2;
                    }
                }
            } else {
                strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
                if (strArr != null) {
                    strZza = Build.CPU_ABI;
                    if (strZza == null) {
                        strZza = Build.CPU_ABI2;
                    }
                } else {
                    strZza = Build.CPU_ABI;
                    if (strZza == null) {
                        strZza = Build.CPU_ABI2;
                    }
                }
            }
            if (TextUtils.isEmpty(strZza)) {
                b(null, "Empty dev arch", rc2Var2);
            } else if (strZza.equalsIgnoreCase("i686")) {
                i3 = 5;
            } else {
                i3 = 5;
            }
            i3 = i;
        } else {
            i3 = i2;
        }
        if (i3 != i) {
            str = "UNSUPPORTED";
        } else if (i3 != 3) {
            str = "ARM7";
        } else if (i3 != 5) {
            str = "X86";
        } else if (i3 != 6) {
            str = "ARM64";
        } else if (i3 != 7) {
            str = "X86_64";
        } else if (i3 != 8) {
            str = "null";
        } else {
            str = "RISCV64";
        }
        rc2Var2.w(5018, 0L, null, null, str);
        return i3;
    }

    public static final void b(byte[] bArr, String str, rc2 rc2Var) {
        StringBuilder sb = new StringBuilder("os.arch:");
        sb.append(a060.OS_ARCH.zza());
        sb.append(";");
        try {
            String[] strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
            if (strArr != null) {
                sb.append("supported_abis:");
                sb.append(Arrays.toString(strArr));
                sb.append(";");
            }
        } catch (IllegalAccessException | NoSuchFieldException unused) {
        }
        sb.append("CPU_ABI:");
        sb.append(Build.CPU_ABI);
        sb.append(";CPU_ABI2:");
        sb.append(Build.CPU_ABI2);
        sb.append(";");
        if (bArr != null) {
            sb.append("ELF:");
            sb.append(Arrays.toString(bArr));
            sb.append(";");
        }
        if (str != null) {
            cy3.s(sb, "dbg:", str, ";");
        }
        rc2Var.w(4007, 0L, null, null, sb.toString());
    }

    public static boolean c(byte b) {
        return b > -65;
    }
}
