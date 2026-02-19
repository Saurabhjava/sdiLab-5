package com;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {
	static Logger logger=LogManager.getLogger(Main.class);
	public static void main(String[] args) {
		logger.info("This is Info log");
		logger.error("This is Error log");
		logger.warn("This is Warning log");
		logger.fatal("This is Fatal log");
		logger.debug("This is Info log");
	}

}
