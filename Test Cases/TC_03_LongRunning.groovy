import com.kms.katalon.core.util.KeywordUtil

KeywordUtil.logInfo("=== Starting TC_03_LongRunning ===")
KeywordUtil.logInfo("Sleeping for 240 seconds (4 minutes)...")

Thread.sleep(240000)

KeywordUtil.logInfo("=== TC_03_LongRunning complete ===")
