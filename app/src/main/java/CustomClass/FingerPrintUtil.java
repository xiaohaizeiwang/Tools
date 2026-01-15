package CustomClass;
import android.accounts.AccountManager;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Environment;
import android.provider.Settings;
import android.widget.Toast;
import androidx.core.content.ContextCompat;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.concurrent.Executor;

import Fragment.InfoRecordFragment;
import Utils.ToastUtil;
import Utils.Verify;

public class FingerPrintUtil {
    public static void checkFingerprint(Activity activity, InfoRecordFragment frg) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            // 获取主线程Executor
            Executor executor = ContextCompat.getMainExecutor(activity);
            // 构建BiometricPrompt
            BiometricPrompt biometricPrompt = new BiometricPrompt.Builder(activity)
                    .setTitle("指纹验证")
                    .setDescription("请验证指纹")
                    .setNegativeButton("取消", executor, (dialog, which) -> {
                        Toast.makeText(activity, "取消验证", Toast.LENGTH_SHORT).show();
                    })
                    .build();
            // 指纹识别回调
            BiometricPrompt.AuthenticationCallback authenticationCallback = new BiometricPrompt.AuthenticationCallback() {
                @Override
                public void onAuthenticationError(int errorCode, CharSequence errString) {
                    super.onAuthenticationError(errorCode, errString);
                    Toast.makeText(activity, "认证错误：" + errString, Toast.LENGTH_SHORT).show();
                }

                @Override
                public void onAuthenticationFailed() {
                    super.onAuthenticationFailed();
                    Toast.makeText(activity, "认证失败", Toast.LENGTH_SHORT).show();
                }

                @Override
                public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult result) {
                    super.onAuthenticationSucceeded(result);
                    frg.m_bSignIn=true;
                    frg.flushView();
                    Toast.makeText(activity, "认证成功", Toast.LENGTH_SHORT).show();
                    // 在此处添加认证成功后的操作，如跳转到主界面等
                }
            };
            // 开始验证指纹
            CancellationSignal cancellationSignal = new CancellationSignal();
            biometricPrompt.authenticate(cancellationSignal, executor, authenticationCallback);
        } else {
            Toast.makeText(activity, "系统版本不支持", Toast.LENGTH_SHORT).show();
        }
    }

    public static void checkFingerprintIO(Activity activity, int nType) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            // 获取主线程Executor
            Executor executor = ContextCompat.getMainExecutor(activity);
            // 构建BiometricPrompt
            BiometricPrompt biometricPrompt = new BiometricPrompt.Builder(activity)
                    .setTitle("指纹验证")
                    .setDescription("请验证指纹")
                    .setNegativeButton("取消", executor, (dialog, which) -> {
                        Toast.makeText(activity, "取消验证", Toast.LENGTH_SHORT).show();
                    })
                    .build();
            // 指纹识别回调
            BiometricPrompt.AuthenticationCallback authenticationCallback = new BiometricPrompt.AuthenticationCallback() {
                @Override
                public void onAuthenticationError(int errorCode, CharSequence errString) {
                    super.onAuthenticationError(errorCode, errString);
                    Toast.makeText(activity, "认证错误：" + errString, Toast.LENGTH_SHORT).show();

                }

                @Override
                public void onAuthenticationFailed() {
                    super.onAuthenticationFailed();
                    Toast.makeText(activity, "认证失败", Toast.LENGTH_SHORT).show();
                }

                @Override
                public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult result) {
                    super.onAuthenticationSucceeded(result);

                    if(Build.VERSION.SDK_INT>=Build.VERSION_CODES.R)
                    {
                        if(!Environment.isExternalStorageManager())
                        {
                            Intent intent=new Intent(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION);
                            activity.startActivity(intent);
                            return ;
                        }
                    }
                    try
                    {
                        if(nType==0)
                        {
                            File file = activity.getApplicationContext().getDatabasePath("Custom.db");

                            Path pSrcPath= Paths.get(file.getAbsolutePath());
                            Path pDstPath=Paths.get("/sdcard/Custom.db");
                            Files.copy(pSrcPath, pDstPath, StandardCopyOption.REPLACE_EXISTING);

                            Toast.makeText(activity, "导出成功", Toast.LENGTH_SHORT).show();
                        }
                        else
                        {
                            File file = activity.getApplicationContext().getDatabasePath("Custom.db");

                            Path pSrcPath=Paths.get("/sdcard/Custom.db");
                            Path pDstPath=Paths.get(file.getAbsolutePath());
                            Files.copy(pSrcPath, pDstPath, StandardCopyOption.REPLACE_EXISTING);

                            Toast.makeText(activity, "导入成功", Toast.LENGTH_SHORT).show();
                        }
                    } catch (Exception e) {
                        ToastUtil.show(activity, e.getMessage());
                    }
                    // 在此处添加认证成功后的操作，如跳转到主界面等
                }
            };
            // 开始验证指纹
            CancellationSignal cancellationSignal = new CancellationSignal();
            biometricPrompt.authenticate(cancellationSignal, executor, authenticationCallback);

        } else {
            Toast.makeText(activity, "系统版本不支持", Toast.LENGTH_SHORT).show();
        }
    }
}

