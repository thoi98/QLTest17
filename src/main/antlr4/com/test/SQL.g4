grammar SQL;

// Top-level entry
prog: query;

// Queries
query: select # selectQuery | insert # insertQuery;

insert:
	'INSERT' 'INTO' ID '(' columns ')' 'VALUES' '(' commaSeparatedParams ')';

select:
	'SELECT' ('*' | columns) 'FROM' ID (whereClause)? (
		orderByClause
	)? (limitClause)? ('FOR' 'UPDATE')?;

whereClause: 'WHERE' columnConditions;

orderByClause: 'ORDER BY' colOrderBy (',' colOrderBy)*;

colOrderBy: ID op = ('ASC' | 'DESC')?;

limitClause: 'LIMIT' (INT | ':' ID);

//columnConditions:
// columnEquation (op = ('AND' | 'OR') columnConditions)* | '(' columnConditions ')';

columnConditions:
	columnEquation (op = ('AND' | 'OR') columnEquation)* (
		op = ('AND' | 'OR') columnConditions
	)*
	| '(' columnConditions ')';

columnEquation:
	ID op = ('=' | '<>' | '!=' | '>' | '=>' | '<' | '<=') ':' ID	# comparisonOp
	| ID 'IN' '(' ':' ID ')'										# inOp
	| ID 'NOT' 'IN' '(' ':' ID ')'									# notInOp
	| ':'? ID 'IS' 'NULL'											# isNullOp
	| ':'? ID 'IS' 'NOT' 'NULL'										# isNotNullOp;

columns: ID (',' ID)*;

commaSeparatedParams: param (',' param)*;

param: ':' ID;

// Lexer Rules
ID: [a-zA-Z_][a-zA-Z_0-9]*;
INT: [0-9]+;
NEWLINE: '\r'? '\n' -> skip;
WS: [ \t]+ -> skip;