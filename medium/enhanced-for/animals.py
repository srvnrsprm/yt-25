#!/usr/bin/python

class Animals:
  def __init__(self, data):
    self.data = data
    self.size = len( data )
    self.current = 0

  def __iter__( self ):
    return self
   
  def __next__( self ):
    if self.current < self.size :
      value = self.current
      self.current += 1
      return self.data[value]
    else:
       raise StopIteration
animals = Animals( ["donkey", "cat", "dog", "elephant"] )
for animal in animals:
  print( animal )
