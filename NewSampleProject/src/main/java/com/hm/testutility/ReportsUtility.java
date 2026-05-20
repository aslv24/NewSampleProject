package com.hm.testutility;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Protocol;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.hm.testbase.Constants;

public class ReportsUtility {

	
	public static ExtentReports generateReport(String reportName) {
		String reportPath=Constants.REPORT_DIR+reportName+Constants.REPORT_TYPE;
		ExtentSparkReporter extentSparkReporter=new ExtentSparkReporter(reportPath);
		
		extentSparkReporter.config().setDocumentTitle("HMS Project");
		extentSparkReporter.config().setReportName("HMS Automation Report");
		extentSparkReporter.config().setTimeStampFormat("dd/MM/yyyy hh:mm:ss a,EEE");
		extentSparkReporter.config().setTheme(Theme.STANDARD);
		extentSparkReporter.config().setEncoding("utf-8");
		extentSparkReporter.config().setProtocol(Protocol.HTTPS);
		extentSparkReporter.config().setCss(".test-status { font-size: 30px; font-weight: bold; }");
		extentSparkReporter.config().setCss(".test-status.passed { color: green; }");
		extentSparkReporter.config().setCss(".test-status.failed { color: red; }");
		extentSparkReporter.config().setCss(".test-status.skipped { color: orange; }");
		extentSparkReporter.config().setCss(".test-status.info { color: blue; }");
		extentSparkReporter.config().setCss(".test-status.warning { color: yellow; }");
		extentSparkReporter.config().setCss(".test-status { color: black; }");
		extentSparkReporter.config().setJs(
			    "document.querySelectorAll('.test-status').forEach(function(element) {" +
			    "element.style.color='blue';" +
			    "element.style.fontSize='18px';" +
			    "element.style.fontWeight='bold';" +
			    "element.style.border='1px solid black';" +
			    "element.style.padding='5px';" +
			    "element.style.borderRadius='5px';" +
			    "element.addEventListener('mouseover', function() {" +
			    "element.style.transform='scale(1.05)';" +
			    "});" +
			    "element.addEventListener('mouseout', function() {" +
			    "element.style.transform='scale(1)';" +
			    "});" +
			    "});"
			);

//		extentSparkReporter.config().setJs("document.querySelectorAll('.test-status').forEach(function(element) { element.style.color = 'blue'; });");
//		extentSparkReporter.config().setJs("document.querySelectorAll('.test-status').forEach(function(element) { element.style.fontSize = '20px'; });");
//		extentSparkReporter.config().setJs("document.querySelectorAll('.test-status').forEach(function(element) { element.style.fontWeight = 'bold'; });");
//		extentSparkReporter.config().setJs("document.querySelectorAll('.test-status').forEach(function(element) { element.style.textTransform = 'uppercase'; });");
//		extentSparkReporter.config().setJs("document.querySelectorAll('.test-status').forEach(function(element) { element.style.textAlign = 'center'; });");
//		extentSparkReporter.config().setJs("	document.querySelectorAll('.test-status').forEach(function(element) { element.style.padding = '10px'; });");	
//		extentSparkReporter.config().setJs("document.querySelectorAll('.test-status').forEach(function(element) { element.style.border = '2px solid black'; });");
//		extentSparkReporter.config().setJs("document.querySelectorAll('.test-status').forEach(function(element) { element.style.borderRadius = '5px'; });");
//		extentSparkReporter.config().setJs("document.querySelectorAll('.test-status').forEach(function(element) { element.style.margin = '10px'; });");
//		extentSparkReporter.config().setJs("document.querySelectorAll('.test-status').forEach(function(element) { element.style.boxShadow = '2px 2px 5px rgba(0, 0, 0, 0.3)'; });");
//		extentSparkReporter.config().setJs("document.querySelectorAll('.test-status').forEach(function(element) { element.style.transition = 'all 0.3s ease'; });");
//		extentSparkReporter.config().setJs("document.querySelectorAll('.test-status').forEach(function(element) { element.addEventListener('mouseover', function() { element.style.transform = 'scale(1.1)'; }); element.addEventListener('mouseout', function() { element.style.transform = 'scale(1)'; }); });");
//		extentSparkReporter.config().setJs("document.querySelectorAll('.test-status').forEach(function(element) { element.addEventListener('click', function() { alert('Test status: ' + element.textContent); }); });");
//		extentSparkReporter.config().setJs("document.querySelectorAll('.test-status').forEach(function(element) { element.addEventListener('dblclick', function() { alert('Double clicked on test status: ' + element.textContent); }); });");	
//		extentSparkReporter.config().setJs("document.querySelectorAll('.test-status').forEach(function(element) { element.addEventListener('contextmenu', function(event) { event.preventDefault(); alert('Right clicked on test status: ' + element.textContent); }); });");	
//		extentSparkReporter.config().setJs("document.querySelectorAll('.test-status').forEach(function(element) { element.addEventListener('dragstart', function() { alert('Started dragging test status: ' + element.textContent); }); });");
//		extentSparkReporter.config().setJs("document.querySelectorAll('.test-status').forEach(function(element) { element.addEventListener('dragend', function() { alert('Stopped dragging test status: ' + element.textContent); }); });");
//		extentSparkReporter.config().setJs("document.querySelectorAll('.test-status').forEach(function(element) { element.addEventListener('drop', function() { alert('Dropped on test status: ' + element.textContent); }); });");
//		extentSparkReporter.config().setJs("document.querySelectorAll('.test-status').forEach(function(element) { element.addEventListener('dragover', function(event) { event.preventDefault(); }); });");
//		extentSparkReporter.config().setJs("document.querySelectorAll('.test-status').forEach(function(element) { element.addEventListener('dragleave', function() { alert('Left test status: ' + element.textContent); }); });");
//		extentSparkReporter.config().setJs("document.querySelectorAll('.test-status').forEach(function(element) { element.addEventListener('dragenter', function() { alert('Entered test status: ' + element.textContent); }); });");	
//		extentSparkReporter.config().setJs("document.querySelectorAll('.test-status').forEach(function(element) { element.addEventListener('scroll', function() { alert('Scrolled on test status: ' + element.textContent); }); });");
//		extentSparkReporter.config().setJs("document.querySelectorAll('.test-status').forEach(function(element) { element.addEventListener('resize', function() { alert('Resized test status: ' + element.textContent); }); });");
//		extentSparkReporter.config().setJs("document.querySelectorAll('.test-status').forEach(function(element) { element.addEventListener('focus', function() { alert('Focused on test status: ' + element.textContent); }); });");
//		extentSparkReporter.config().setJs("document.querySelectorAll('.test-status').forEach(function(element) { element.addEventListener('blur', function() { alert('Blurred from test status: ' + element.textContent); }); });");
//		extentSparkReporter.config().setJs("document.querySelectorAll('.test-status').forEach(function(element) { element.addEventListener('change', function() { alert('Changed test status: ' + element.textContent); }); });");
//		extentSparkReporter.config().setJs("document.querySelectorAll('.test-status').forEach(function(element) { element.addEventListener('input', function() { alert('Input on test status: ' + element.textContent); }); });");
//		extentSparkReporter.config().setJs("document.querySelectorAll('.test-status').forEach(function(element) { element.addEventListener('submit', function() { alert('Submitted test status: ' + element.textContent); }); });");
		
		ExtentReports extentReports=new ExtentReports();
		extentReports.attachReporter(extentSparkReporter);
		
		return extentReports;
	}
}
