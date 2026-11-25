package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y30 {
    public static mb20 a(String str) {
        mb20 mb20Var;
        if (str == null) {
            return null;
        }
        int length = str.length();
        mb20 mb20Var2 = mb20.d;
        int i = 16;
        int i2 = 0;
        if (length == 32) {
            mb20Var = null;
            if (str.length() != 32) {
                mb20Var2 = mb20Var;
            } else {
                long j = 0;
                while (true) {
                    if (i2 >= 16) {
                        long j2 = 0;
                        while (true) {
                            if (i >= 32) {
                                if (j != 0 || j2 != 0) {
                                    mb20Var2 = new mb20(j, j2);
                                    break;
                                }
                                break;
                            }
                            long j3 = j2 << 4;
                            char cCharAt = str.charAt(i);
                            if ((cCharAt >>> '\b') == 0) {
                                long j4 = mpf.b[cCharAt];
                                if (j4 >= 0) {
                                    j2 = j3 | j4;
                                    i++;
                                }
                            }
                        }
                    } else {
                        long j5 = j << 4;
                        char cCharAt2 = str.charAt(i2);
                        if ((cCharAt2 >>> '\b') == 0) {
                            long j6 = mpf.b[cCharAt2];
                            if (j6 >= 0) {
                                j = j5 | j6;
                                i2++;
                            }
                        }
                    }
                    mb20Var2 = mb20Var;
                }
            }
        } else if (length != 36) {
            mb20Var2 = null;
            mb20Var = null;
        } else if (str.length() != 36) {
            mb20Var = null;
            mb20Var2 = mb20Var;
        } else {
            long j7 = 0;
            while (true) {
                if (i2 >= 8) {
                    if (str.charAt(8) == '-') {
                        int i3 = 9;
                        long j8 = 0;
                        while (true) {
                            if (i3 >= 13) {
                                if (str.charAt(13) == '-') {
                                    int i4 = 14;
                                    long j9 = 0;
                                    mb20Var = null;
                                    while (true) {
                                        if (i4 >= 18) {
                                            if (str.charAt(18) == '-') {
                                                int i5 = 19;
                                                long j10 = 0;
                                                while (true) {
                                                    if (i5 >= 23) {
                                                        if (str.charAt(23) == '-') {
                                                            int i6 = 24;
                                                            long j11 = 0;
                                                            while (true) {
                                                                if (i6 >= 36) {
                                                                    long j12 = (j7 << 32) | (j8 << 16) | j9;
                                                                    long j13 = (j10 << 48) | j11;
                                                                    if (j12 != 0 || j13 != 0) {
                                                                        mb20Var2 = new mb20(j12, j13);
                                                                        break;
                                                                    }
                                                                    break;
                                                                }
                                                                long j14 = j11 << 4;
                                                                char cCharAt3 = str.charAt(i6);
                                                                if ((cCharAt3 >>> '\b') != 0) {
                                                                    break;
                                                                }
                                                                long j15 = mpf.b[cCharAt3];
                                                                if (j15 < 0) {
                                                                    break;
                                                                }
                                                                j11 = j14 | j15;
                                                                i6++;
                                                            }
                                                        } else {
                                                            break;
                                                        }
                                                    } else {
                                                        long j16 = j10 << 4;
                                                        char cCharAt4 = str.charAt(i5);
                                                        if ((cCharAt4 >>> '\b') != 0) {
                                                            break;
                                                        }
                                                        long j17 = mpf.b[cCharAt4];
                                                        if (j17 < 0) {
                                                            break;
                                                        }
                                                        j10 = j16 | j17;
                                                        i5++;
                                                    }
                                                }
                                            } else {
                                                break;
                                            }
                                        } else {
                                            long j18 = j9 << 4;
                                            char cCharAt5 = str.charAt(i4);
                                            if ((cCharAt5 >>> '\b') != 0) {
                                                break;
                                            }
                                            long j19 = mpf.b[cCharAt5];
                                            if (j19 < 0) {
                                                break;
                                            }
                                            j9 = j18 | j19;
                                            i4++;
                                        }
                                    }
                                } else {
                                    break;
                                }
                            } else {
                                long j20 = j8 << 4;
                                char cCharAt6 = str.charAt(i3);
                                if ((cCharAt6 >>> '\b') == 0) {
                                    long j21 = mpf.b[cCharAt6];
                                    if (j21 >= 0) {
                                        j8 = j20 | j21;
                                        i3++;
                                    }
                                }
                            }
                        }
                    } else {
                        break;
                    }
                } else {
                    long j22 = j7 << 4;
                    char cCharAt7 = str.charAt(i2);
                    if ((cCharAt7 >>> '\b') == 0) {
                        long j23 = mpf.b[cCharAt7];
                        if (j23 >= 0) {
                            j7 = j22 | j23;
                            i2++;
                        }
                    }
                }
                mb20Var = null;
                break;
            }
            mb20Var2 = mb20Var;
        }
        return mb20Var2 != null ? mb20Var2 : mb20Var;
    }

    public final egh serializer() {
        return x30.a;
    }
}
